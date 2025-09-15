import { Component, inject, OnInit } from '@angular/core';
import { FormControl, FormGroup, FormsModule, ReactiveFormsModule, Validators } from '@angular/forms';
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
import { mustMatch } from 'app/utils/must-match.validator';
import { jwtDecode } from 'jwt-decode';
import { ToastrService } from 'ngx-toastr';

@Component({
  selector: 'app-usuarios-atualizar',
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
  templateUrl: './usuarios-atualizar.component.html',
  styleUrl: './usuarios-atualizar.component.scss'
})
export class UsuariosAtualizarComponent implements OnInit {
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
  header_txt = ['Home', 'Usuarios', 'Editar'];

  placeholderNome = this.translate.instant('Nome');
  placeholderSobrenome = this.translate.instant('Sobrenome');
  placeholderEmail = this.translate.instant('Email');
  placeholderSenha = this.translate.instant('senha');
  placeholderNomeSocial = this.translate.instant('Nome_social');
  atualizarUsuario = this.translate.instant('Atualizar usuario');
  atualizadoUsuario = this.translate.instant('Usuario atualizado com sucesso');

  ngOnInit(): void {
    this.userId = this.route.snapshot.paramMap.get('id');
    this.findGruposAcessoParaUsuairo();
    this.findById();
    this.usuarioForm = new FormGroup({
          senha: new FormControl(null),
          confirmarSenha: new FormControl(null),
          nome: new FormControl([this.usuario.nome, [Validators.required]]),
          status: new FormControl([this.usuario.status, [Validators.required]]),
          grupoAcesso: new FormControl([this.usuario.grupoAcesso, [Validators.required]]),
          email: new FormControl([this.usuario.email, [Validators.required, Validators.email]]),
          nomeSocial: new FormControl([this.usuario.nomeSocial]),
          sobrenome: new FormControl([this.usuario.sobrenome]),
        },

        {
          validators: mustMatch('senha', 'confirmarSenha'),
        }
      );
  }

  findGruposAcessoParaUsuairo(): void {
    this.service.findGruposAcessoParaUsuairo().subscribe(
      (resposta: GrupoAcessoConta[]) => {
        this.grupos = resposta;
      },
      (ex: any) => {
        this.toastService.error(ex.error.error);
      }
    );
  }

  findById(): void {
    this.service.findById(this.userId).subscribe(
      (resposta: UsuariosConta) => {
        this.usuario = resposta;
        this.usuario.grupoAcesso = resposta.tipoAcessoId;
        this.usuario.criadoEm = resposta.criadoEm;
      },
      (ex: any)  => {
        this.toastService.error(ex.error.error);
      }
    );
  }

  atualizar(): void {

    if (this.usuarioForm.invalid) return;
    const payload = {
      ...this.usuario,
      senha: this.usuarioForm.get('senha')?.value
    };

    this.service.update(this.usuario).subscribe(
      resposta => {
        this.toastService.success(this.atualizadoUsuario, this.atualizarUsuario);
        this.router.navigateByUrl('/conta/usuarios');
      },
      ex => {
        this.toastService.error(ex.error.message);
        this.router.navigateByUrl('/conta/usuarios');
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
