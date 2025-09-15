import { Component, inject, OnInit } from '@angular/core';
import { FormBuilder, FormsModule, ReactiveFormsModule, Validators } from '@angular/forms';
import { MatButtonModule } from '@angular/material/button';
import { MatCardModule } from '@angular/material/card';
import { MatOptionModule } from '@angular/material/core';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatInputModule } from '@angular/material/input';
import { MatSelectModule } from '@angular/material/select';
import { Router } from '@angular/router';
import { TokenService } from '@core';
import { TranslateModule, TranslateService } from '@ngx-translate/core';
import { PageHeaderComponent } from '@shared';
import { GrupoAcesso } from 'app/model/admin/grupoAcesso';
import { Usuarios } from 'app/model/admin/usuarios';
import { UsuariosAdminService } from 'app/services/admin/usuariosAdmin.service';
import { jwtDecode } from 'jwt-decode';
import { ToastrService } from 'ngx-toastr';

@Component({
  selector: 'app-usuarios-admin-criar',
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
  templateUrl: './usuarios-admin-criar.component.html',
  styleUrl: './usuarios-admin-criar.component.scss',
})
export class UsuariosAdminCriarComponent implements OnInit {
  private readonly router = inject(Router);
  private readonly fb = inject(FormBuilder);
  private readonly tokenService = inject(TokenService);
  private readonly toastService = inject(ToastrService);
  private readonly translate = inject(TranslateService);
  private readonly service = inject(UsuariosAdminService);

  header_txt = ['Home', 'Usuarios', 'Criar'];

  ngOnInit(): void {
    this.listaGruposDeAcessos();
  }

  toke = this.tokenService.getToken();
  decode: any = jwtDecode(this.toke);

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

  usuarioForm = this.fb.nonNullable.group({
    nome: ['', [Validators.required]],
    status: [true, [Validators.required]],
    email: ['', [Validators.required, Validators.email]],
    senha: ['', [Validators.required]],
    grupoAcesso: ['', [Validators.required]],
    administrador: [null],
    sobrenome: [''],
    nomeSocial: [''],
  });
  usuarios: Usuarios[] = [];
  grupos: GrupoAcesso[] = [];

  usuarioCriado = this.translate.instant('Usuario_criado_com_sucesso');
  usuarioNovo = this.translate.instant('Novo_usuario');
  titulo = this.translate.instant('Usuarios');

  placeholderNome = this.translate.instant('Nome');
  placeholderSobrenome = this.translate.instant('Sobrenome');
  placeholderEmail = this.translate.instant('Email');
  placeholderSenha = this.translate.instant('senha');
  placeholderNomeSocial = this.translate.instant('Nome_social');

  eHAdmin(): boolean {
    if (this.decode?.scope === 'ADMIN') {
      return true;
    }
    return false;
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

  criar(): void {
    this.usuario.nome = this.usuarioForm.get('nome')?.value;
    this.usuario.status = this.usuarioForm.get('status')?.value;
    this.usuario.email = this.usuarioForm.get('email')?.value;
    this.usuario.senha = this.usuarioForm.get('senha')?.value;
    this.usuario.grupoAcesso = this.usuarioForm.get('grupoAcesso')?.value;
    this.usuario.administrador = this.usuarioForm.get('administrador')?.value;
    this.usuario.sobrenome = this.usuarioForm.get('sobrenome')?.value;
    this.usuario.nomeSocial = this.usuarioForm.get('nomeSocial')?.value;

    this.service.create(this.usuario).subscribe(
      resposta => {
        this.toastService.success(this.usuarioCriado, this.usuarioNovo);
        this.router.navigate(['usuariosAdmin']);
      },
      ex => {
        console.log(ex);
        // this.toastService.error(this.translate.instant(ex.error));
      }
    );
  }

  voltar(): void {
    this.router.navigateByUrl('usuariosAdmin');
  }
}
