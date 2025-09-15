import { HttpClient } from '@angular/common/http';
import { Injectable, inject } from '@angular/core';
import { Observable } from 'rxjs';
import { Page } from 'app/model/page';

@Injectable({
  providedIn: 'root'
})
export class MenusContaService {

  protected readonly http = inject(HttpClient);

  listaMenusNaConta(usuario?: string) {
    return this.http.get<any>(`/menus_conta/listar`);
  }
}
