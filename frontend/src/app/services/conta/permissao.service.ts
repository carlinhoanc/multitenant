import { HttpClient } from '@angular/common/http';
import { inject, Injectable } from '@angular/core';
import { Page } from 'app/model/page';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root',
})
export class PermissaoService  {

  constructor() {}
  protected readonly http = inject(HttpClient);

  listaPermissoesDoUsuario() {

    return this.http.get<any>(`/grupoacesso/usuario/listar`);
  }

  buscarPermissoesDoUsuario(params: any): Observable<any>  {

    return this.http.post<any>(`/grupoacesso/usuario/permissoes`, params);
  }
}
