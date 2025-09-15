import { Component, inject, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { AuthService, MenuService, TokenService } from '@core';
import { MatIconModule } from '@angular/material/icon';
import { MatMenuModule } from '@angular/material/menu';
import { MatButtonModule } from '@angular/material/button';
import { jwtDecode } from 'jwt-decode';
import { ContasService } from 'app/services/admin/contas.service';
import { MenusContaService } from 'app/services/conta/menusConta.service';
import { ContaUsuarioLogin } from 'app/model/admin/contas';
import { PermissaoService } from 'app/services/conta/permissao.service';

@Component({
  selector: 'app-tenant-selector',
  imports: [MatButtonModule, MatIconModule, MatMenuModule],
  templateUrl: './tenant-selector.component.html',
  styleUrl: './tenant-selector.component.scss'
})

export class TenantSelectorComponent implements OnInit {

  private readonly tokenService = inject(TokenService);
  private readonly contasService = inject(ContasService);
  private readonly menusContaService = inject(MenusContaService);
  private readonly menuService = inject(MenuService);
  private readonly authService = inject(AuthService);
  private readonly usuariosService = inject(PermissaoService);

  contas: ContaUsuarioLogin[] = [];
  loading = true;
  contaSelecionada: string = '';
  toke = this.tokenService.getToken();
  decode:any = jwtDecode(this.toke);
  constructor(private router: Router) {}

  ngOnInit(): void {
    this.contas = this.tokenService.getschemas();
    this.loading = false;
    this.contaSelecionada = this.tokenService.getTenant();

    if(this.contaSelecionada == null || this.contaSelecionada == undefined || this.contaSelecionada == '' ){
      this.contaSelecionada = 'admin';
    }

    if(!this.eHUsuario()){
      this.contas.unshift(
        {
          schema: "admin",
          conta: "Adminstrativo",
          selecionado: false
        });
      } else {
        if (this.contas.length === 1) {
          this.contas[0].selecionado = false;
          this.contaSelecionada = this.contas[0].schema;
        }
      }
      this.selecionarConta(this.contaSelecionada);

    this.contas.forEach(conta => {
      conta.selecionado = false;
      if (conta.schema === this.contaSelecionada) {
        conta.selecionado = true;
      }
    });
  }

  buscarContas(): void {
    this.contas = this.tokenService.getschemas();
    this.contaSelecionada = this.tokenService.getTenant();
    this.contas.forEach(conta => {
      conta.selecionado = false;
      if (conta.schema === this.contaSelecionada) {
        conta.selecionado = true;
      }
    });
  }

  eHUsuario() : boolean{
    if(this.decode?.scope === 'USUARIOS' ) {
      return true;
    }
    return false;
  }

  selecionarConta(contas: string): void {
    localStorage.setItem('tenant', contas);

    if(contas !== "admin"){
      var contaselecionada = this.contasService.selecionarConta(contas).subscribe({
        next: () => {
          this.menusContaService.listaMenusNaConta(this.decode?.id).subscribe({
            next: (menu) => {
              localStorage.setItem('menu', JSON.stringify(menu));
              this.menuService.addNamespace(menu, 'menu');
              this.menuService.set(menu);
            },
            error: (err) => { console.log(err); }
          });

          // this.usuariosService.listaPermissoesDoUsuario(this.decode?.id).subscribe({
          //   next: (permissoes) => {
          //     localStorage.setItem('permissoes', JSON.stringify(permissoes));
          //     this.menuService.addNamespace(permissoes, 'permissoes');
          //     this.menuService.set(permissoes);
          //   },
          //   error: (err) => { console.log(err); }
          // });

          this.router.navigate(['/dashboard']);
        },
        error: (err) => {
          console.log(err);
        }
      });
    } else {

      this.authService.menu().subscribe({
        next: (menu) => {
          localStorage.setItem('menu', JSON.stringify(menu));
          this.menuService.addNamespace(menu, 'menu');
          this.menuService.set(menu);
        },
        error: (err) => { console.log(err); }
      });


      this.router.navigate(['/dashboard']);
    }
  }
}
