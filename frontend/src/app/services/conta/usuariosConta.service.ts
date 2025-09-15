import { HttpClient } from '@angular/common/http';
import { inject, Injectable } from '@angular/core';
import { Page } from 'app/model/page';
import { UsuariosConta } from 'app/model/conta/usuariosConta';
import { Observable } from 'rxjs';
import { GrupoAcessoConta } from 'app/model/conta/grupoAcessoConta';

@Injectable({
  providedIn: 'root',
})
export class UsuariosContaService {
  constructor() {}

  protected readonly http = inject(HttpClient);

  findById(id: any): Observable<UsuariosConta> {
    return this.http.get<UsuariosConta>(`/usuario/conta/ver/${id}`);
  }

  findAll(params: any): Observable<Page<UsuariosConta>> {
    return this.http.post<Page<UsuariosConta>>('/usuario/conta/listar', params);
  }

  findGruposAcessoParaUsuairo(): Observable<GrupoAcessoConta[]> {
    return this.http.get<GrupoAcessoConta[]>('/grupoacesso/usuario/listar');
  }

  create(usuarios: UsuariosConta): Observable<UsuariosConta> {
    return this.http.post<UsuariosConta>(`/usuario/conta/criar`, usuarios);
  }

  update(usuarios: UsuariosConta): Observable<UsuariosConta> {
    return this.http.put<UsuariosConta>(`/usuario/conta/atualizar/${usuarios.id}`, usuarios);
  }

  delete(usuarios: UsuariosConta): Observable<UsuariosConta> {
    return this.http.put<UsuariosConta>(`/usuario/conta/delete/${usuarios.id}`, usuarios);
  }

  poderCriar(): Observable<boolean> {
    return this.http.get<boolean>('/usuario/conta/poder_criar');
  }
}
