import { Injectable, inject } from '@angular/core';
import { BehaviorSubject, catchError, iif, map, merge, of, share, switchMap, tap } from 'rxjs';
import { filterObject, isEmptyObject } from './helpers';
import { User } from './interface';
import { LoginService } from './login.service';
import { TokenService } from './token.service';

@Injectable({
  providedIn: 'root',
})
export class AuthService {
  private readonly loginService = inject(LoginService);
  private readonly tokenService = inject(TokenService);

  private user$ = new BehaviorSubject<User>({});
  private change$ = merge(
    this.tokenService.change(),
    this.tokenService.refresh().pipe(switchMap(() => this.refresh()))
  ).pipe(
    switchMap(() => this.assignUser()),
    share()
  );

  init() {
    return new Promise<void>(resolve => this.change$.subscribe(() => resolve()));
  }

  change() {
    return this.change$;
  }

  check() {
    return this.tokenService.valid();
  }

  login(username: string, password: string) {
    return this.loginService.login(username, password).pipe(
      tap(token => this.tokenService.set(token)),
      map(() => this.check())
    );
  }

  refresh() {
    return this.loginService
      .refresh(this.tokenService.getRefreshToken())
      .pipe(
        catchError(() => of(undefined)),
        tap(token => this.tokenService.set(token)),
        map(() => this.check())
      );
  }

  logout() {

    localStorage.removeItem('tenant');
    var retorno:any = this.loginService
    .logout(this.tokenService.getRefreshToken())
    .pipe(
      tap(() => this.tokenService.clear()),
      map(() => !this.check()),
    );
    localStorage.removeItem('menu');

    return retorno;
  }

  user() {
    return this.user$.pipe(share());
  }

  menu() {

    const usuario: number | string | any = this.tokenService.gerUsuarioToken();

    return iif(() => this.check(), this.loginService.listaMenusUsuarios(usuario?.id), of([]));
  }

  private assignUser() {
    if (!this.check()) {
      return of({}).pipe(tap(user => this.user$.next(user)));
    }

    if (!isEmptyObject(this.user$.getValue())) {
      return of(this.user$.getValue());
    }

    const usuario: number | string | any = this.tokenService.gerUsuarioToken();
    return this.loginService.usuario(usuario?.id).pipe(tap(user => this.user$.next(user)));
  }
}
