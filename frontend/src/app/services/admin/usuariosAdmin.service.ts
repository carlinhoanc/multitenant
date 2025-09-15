import { HttpClient } from '@angular/common/http';
import { inject, Injectable } from '@angular/core';
import { GrupoAcesso } from 'app/model/admin/grupoAcesso';
import { Usuarios } from 'app/model/admin/usuarios';
import { Page } from 'app/model/page';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root',
})
export class UsuariosAdminService {
  constructor() {}

  protected readonly http = inject(HttpClient);

  findById(id: any): Observable<Usuarios> {
    return this.http.get<Usuarios>(`/usuario/admin/ver/${id}`);
  }

  findAll(params: any): Observable<Page<Usuarios>> {
    return this.http.post<Page<Usuarios>>('/usuario/admin/listar', params);
  }

  findGruposAcessoAdmin(): Observable<GrupoAcesso[]> {
    return this.http.get<GrupoAcesso[]>('/grupoacesso/admin/listar');
  }

  create(usuarios: Usuarios): Observable<Usuarios> {
    return this.http.post<Usuarios>(`/usuario/admin/criar`, usuarios);
  }

  update(usuarios: Usuarios): Observable<Usuarios> {
    return this.http.put<Usuarios>(`/usuario/admin/atualizar/${usuarios.id}`, usuarios);
  }

  deleteUsuarioAdmin(usuarios: Usuarios) {
    return this.http.put<Usuarios>(`/usuario/admin/delete/${usuarios.id}`, usuarios);
  }
}
