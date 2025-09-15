import { HttpClient } from '@angular/common/http';
import { Injectable, inject } from '@angular/core';
import { Token } from './interface';

@Injectable({
  providedIn: 'root',
})
export class LoginService {
  protected readonly http = inject(HttpClient);

  login(username: string, password: string) {
    return this.http.post<Token>('/auth/login', { username, password });
  }

  refresh(refreshToken: any) {
    return this.http.post<Token>('/auth/refresh', {refreshToken});
  }

  logout(refreshToken: any) {
    return this.http.post<any>('/auth/logout', {refreshToken});
  }

  usuario(usuario?: string) {
    return this.http.get<any>(`/usuario`);
  }

  listaUsuarios() {
    return this.http.get<any>('/usuario/listar');
  }

  listaMenusUsuarios(usuario?: string) {
    return this.http.get<any>(`/menus/listar`);
  }
}
