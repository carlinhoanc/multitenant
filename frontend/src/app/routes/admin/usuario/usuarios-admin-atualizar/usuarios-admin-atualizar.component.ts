import { Component, inject, OnInit } from '@angular/core';
import {
  FormBuilder,
  FormControl,
  FormGroup,
  FormsModule,
  ReactiveFormsModule,
  Validators,
} from '@angular/forms';
import { MatButtonModule } from '@angular/material/button';
import { MatCardModule } from '@angular/material/card';
import { MatOptionModule } from '@angular/material/core';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatInputModule } from '@angular/material/input';
import { MatSelectModule } from '@angular/material/select';
import { ActivatedRoute, Router } from '@angular/router';
import { TokenService } from '@core';
import { TranslateModule, TranslateService } from '@ngx-translate/core';
import { PageHeaderComponent } from '@shared';
import { GrupoAcesso } from 'app/model/admin/grupoAcesso';
import { Usuarios } from 'app/model/admin/usuarios';
import { UsuariosAdminService } from 'app/services/admin/usuariosAdmin.service';
import { jwtDecode } from 'jwt-decode';
import { ToastrService } from 'ngx-toastr';

@Component({
  selector: 'app-usuarios-admin-atualizar',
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
  ],
  templateUrl: './usuarios-admin-atualizar.component.html',
  styleUrl: './usuarios-admin-atualizar.component.scss',
})
export class UsuariosAdminAtualizarComponent implements OnInit {
  private readonly router = inject(Router);
  private readonly route = inject(ActivatedRoute);
  private readonly tokenService = inject(TokenService);
  private readonly toastService = inject(ToastrService);
  private readonly translate = inject(TranslateService);
  private readonly service = inject(UsuariosAdminService);

  toke = this.tokenService.getToken();
  decode: any = jwtDecode(this.toke);
  userId: any;
  usuarios: Usuarios[] = [];
  grupos: GrupoAcesso[] = [];
  usuario: Usuarios = {
    status: true,
    nome: '',
    email: '',
    senha: '',
    sobrenome: '',
    nomeSocial: '',
    administrador: false,
    grupoAcesso: '',
  };
  titulo = this.translate.instant('Usuarios');
  header_txt = ['Home', 'Usuarios', 'Editar'];
  usuarioForm: any;

  placeholderNome = this.translate.instant('Nome');
  placeholderSobrenome = this.translate.instant('Sobrenome');
  placeholderEmail = this.translate.instant('Email');
  placeholderSenha = this.translate.instant('senha');
  placeholderNomeSocial = this.translate.instant('Nome_social');
  atualizarUsuario = this.translate.instant('Atualizar usuario');
  atualizadoUsuario = this.translate.instant('Usuario atualizado com sucesso');

  ngOnInit(): void {
    this.userId = this.route.snapshot.paramMap.get('id');
    this.listaGruposDeAcessos();
    this.findById();
    this.usuarioForm = new FormGroup({
      senha: new FormControl(null),
      nome: new FormControl([this.usuario.nome, [Validators.required]]),
      status: new FormControl([this.usuario.status, [Validators.required]]),
      grupoAcesso: new FormControl([this.usuario.grupoAcesso, [Validators.required]]),
      administrador: new FormControl([this.usuario.administrador]),
      email: new FormControl([this.usuario.email, [Validators.required, Validators.email]]),
      nomeSocial: new FormControl([this.usuario.nomeSocial]),
      sobrenome: new FormControl([this.usuario.sobrenome]),
    });
  }

  listaGruposDeAcessos(): void {
    this.service.findGruposAcessoAdmin().subscribe(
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
        this.usuario.administrador = resposta.ehAdministrador;
        this.usuario.grupoAcesso = resposta.tipoAcessoId;
      },
      ex => {
        this.toastService.error(ex.error.error);
      }
    );
  }

  atualizar(): void {
    this.service.update(this.usuario).subscribe(
      resposta => {
        this.toastService.success(this.atualizadoUsuario, this.atualizarUsuario);
        this.router.navigate(['usuariosAdmin']);
      },
      ex => {
        this.toastService.error(ex.error.error);
      }
    );
  }

  voltar(): void {
    this.router.navigateByUrl('usuariosAdmin');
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

  public opAdmin: any[] = [
    { value: true, title: this.translate.instant('Sim') },
    { value: false, title: this.translate.instant('Nao') },
  ];
}
