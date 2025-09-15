import { inject, Injectable } from '@angular/core';
import { FiltroPermissao, Permissao } from 'app/model/conta/permissao';
import { PermissaoService } from 'app/services/conta/permissao.service';
import { Observable } from 'rxjs';
import { map } from 'rxjs/operators';

@Injectable({
  providedIn: 'root'
})
export class PermissaoValidator {

  private readonly permissaoService = inject(PermissaoService);

  constructor() {}

  permissaoComponente(componente: string, tipo: string): Observable<boolean> {
    const filtroPermissao: FiltroPermissao = { componente, tipo };

    return this.permissaoService.buscarPermissoesDoUsuario(filtroPermissao).pipe(
      map((data: Permissao[]) =>
        data.length > 0 &&
        filtroPermissao.tipo &&
        Object.prototype.hasOwnProperty.call(data[0], filtroPermissao.tipo) &&
        (data[0] as any)[filtroPermissao.tipo]
      )
    );
  }
}

export default PermissaoValidator;
