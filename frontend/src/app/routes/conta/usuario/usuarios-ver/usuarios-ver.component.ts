import { Component, inject, OnInit } from '@angular/core';
import { FormControl, FormGroup, FormsModule, ReactiveFormsModule } from '@angular/forms';
import { MatButtonModule } from '@angular/material/button';
import { MatCardModule } from '@angular/material/card';
import { MatOptionModule } from '@angular/material/core';
import { MatDatepickerModule } from '@angular/material/datepicker';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatInputModule } from '@angular/material/input';
import { MatSelectModule } from '@angular/material/select';
import { ActivatedRoute, Router } from '@angular/router';
import { TokenService } from '@core';
import { TranslateModule, TranslateService } from '@ngx-translate/core';
import { PageHeaderComponent } from '@shared';
import { GrupoAcessoConta } from 'app/model/conta/grupoAcessoConta';
import { UsuariosConta } from 'app/model/conta/usuariosConta';
import { UsuariosContaService } from 'app/services/conta/usuariosConta.service';
import { jwtDecode } from 'jwt-decode';
import { ToastrService } from 'ngx-toastr';

@Component({
  selector: 'app-usuarios-ver',
  imports: [
      FormsModule,
      TranslateModule,
      MatButtonModule,
      MatFormFieldModule,
      MatInputModule,
      MatSelectModule,
      MatCardModule,
      MatOptionModule,
      PageHeaderComponent,
      ReactiveFormsModule,
      MatDatepickerModule,
  ],
  templateUrl: './usuarios-ver.component.html',
  styleUrl: './usuarios-ver.component.scss'
})
export class UsuariosVerComponent implements OnInit {
  private readonly router = inject(Router);
  private readonly route = inject(ActivatedRoute);
  private readonly tokenService = inject(TokenService);
  private readonly toastService = inject(ToastrService);
  private readonly translate = inject(TranslateService);
  private readonly service = inject(UsuariosContaService);

  toke = this.tokenService.getToken();
  decode: any = jwtDecode(this.toke);
  userId: any;
  usuarioForm: any;
  usuarios: UsuariosConta[] = [];
  grupos: GrupoAcessoConta[] = [];
  usuario: UsuariosConta = {
    status: true,
    nome: '',
    email: '',
    sobrenome: '',
    nomeSocial: '',
    grupoAcesso: '',
    dataCancelamento: '',
    criadoEm: '',
    tipoAcessoId: null
  };
  titulo = this.translate.instant('Usuarios');
  header_txt = ['Home', 'Usuarios', 'Ver'];

  ngOnInit(): void {

    this.userId = this.route.snapshot.paramMap.get('id');
    this.findGruposAcessoParaUsuairo();
    this.findById();
    this.usuarioForm = new FormGroup({
      nome: new FormControl({value: this.usuario.nome , disabled: true}),
      status: new FormControl({value: this.usuario.status , disabled: true}),
      grupoAcesso: new FormControl({value: this.usuario.grupoAcesso , disabled: true}),
      email: new FormControl({value: this.usuario.email, disabled: true}),
      nomeSocial: new FormControl({value: this.usuario.nomeSocial , disabled: true}),
      sobrenome: new FormControl({value: this.usuario.sobrenome , disabled: true}),
      dataCancelamento: new FormControl({value: this.usuario.dataCancelamento , disabled: true}),
      criadoEm: new FormControl({value: this.usuario.criadoEm , disabled: true}),
    });
  }

  findGruposAcessoParaUsuairo(): void {
    this.service.findGruposAcessoParaUsuairo().subscribe(
      resposta => {
        this.grupos = resposta;
      },
      ex => {
        this.toastService.error(ex.error.error);
      }
    );
  }

  findById(): void {
    this.service.findById(this.userId).subscribe(
      resposta => {
        this.usuario = resposta;
        this.usuario.grupoAcesso = resposta.tipoAcessoId;
        this.usuario.criadoEm = resposta.criadoEm;
      },
      ex => {
        this.toastService.error(ex.error.error);
      }
    );
  }

  voltar(): void {
    this.router.navigateByUrl('/conta/usuarios');
  }

  eHAdmin(): boolean {
    if (this.decode?.scope === 'ADMIN') {
      return true;
    }
    return false;
  }

  public opStatus: any[] = [
    { value: true, title: this.translate.instant('Ativo') },
    { value: false, title: this.translate.instant('Inativo') },
  ];
}
