import { HttpClient } from '@angular/common/http';
import { Injectable, inject } from '@angular/core';
import { Observable } from 'rxjs';
import { Page } from 'app/model/page';
import { Contas, ContaUsuarioLogin } from 'app/model/admin/contas';

@Injectable({
  providedIn: 'root'
})
export class ContasService {

  protected readonly http = inject(HttpClient);

  findById(id: any): Observable<Contas> {
    return this.http.get<Contas>(`/contas/ver/${id}`);
  }

  findAll(params: any): Observable<Page<Contas>> {
    return this.http.post<Page<Contas>>('/contas/listar', params );
  }

  findAll2(): Observable<Contas[]> {
    return this.http.get<Contas[]>('/contas/listar');
  }

  create(contas: Contas): Observable<Contas> {
    return this.http.post<Contas>(`/contas/criar`, contas);
  }

  update(contas: Contas): Observable<Contas> {
    return this.http.put<Contas>(`/contas/atualizar/${contas.id}`, contas);
  }

  deleteConta(contas: Contas, desativar: boolean  = false): Observable<Contas> {
    if (desativar) {
      return this.desativarConta(contas);
    }
    return this.http.put<Contas>(`/contas/delete/${contas.id}`, contas);
  }

  desativarConta(contas: Contas) {
    return this.http.put<Contas>(`/contas/desativar/${contas.id}`, contas);
  }

  selecionarConta(schema: string) {
    return this.http.post<ContaUsuarioLogin>(`/contas/select-schema?schema=${schema}`,{});
  }
}
