import { HttpClient } from '@angular/common/http';
import { Injectable, inject } from '@angular/core';
import { Observable } from 'rxjs';
import { Page } from 'app/model/page';
import { tarefaCategoria } from 'app/model/conta/tarefas';

@Injectable({
  providedIn: 'root'
})
export class TarefaCategoriaService {

  protected readonly http = inject(HttpClient);

  findById(id: any): Observable<tarefaCategoria> {
    return this.http.get<tarefaCategoria>(`/tarefas_categorias/ver/${id}`);
  }

  findAll(params: any): Observable<Page<tarefaCategoria>> {
    return this.http.post<Page<tarefaCategoria>>('/tarefas_categorias/listar', params );
  }

  findAll2(): Observable<tarefaCategoria[]> {
    return this.http.get<tarefaCategoria[]>('/tarefas_categorias/listar');
  }

  create(tarefaCategoria: tarefaCategoria): Observable<tarefaCategoria> {
    return this.http.post<tarefaCategoria>(`/tarefas_categorias/criar`, tarefaCategoria);
  }

  update(tarefaCategoria: tarefaCategoria): Observable<tarefaCategoria> {
    return this.http.put<tarefaCategoria>(`/tarefas_categorias/atualizar/${tarefaCategoria.id}`, tarefaCategoria);
  }

  deleteTarefa(tarefaCategoria: tarefaCategoria) {
    return this.http.put<tarefaCategoria>(`/tarefas_categorias/delete/${tarefaCategoria.id}`, tarefaCategoria);
  }


}
