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
import { Usuarios } from 'app/model/admin/usuarios';
import { GrupoAcessoConta } from 'app/model/conta/grupoAcessoConta';
import { UsuariosContaService } from 'app/services/conta/usuariosConta.service';
import { jwtDecode } from 'jwt-decode';
import { ToastrService } from 'ngx-toastr';

@Component({
  selector: 'app-usuarios-criar',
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
  templateUrl: './usuarios-criar.component.html',
  styleUrl: './usuarios-criar.component.scss'
})
export class UsuariosCriarComponent implements OnInit {

  private readonly router = inject(Router);
  private readonly fb = inject(FormBuilder);
  private readonly tokenService = inject(TokenService);
  private readonly toastService = inject(ToastrService);
  private readonly translate = inject(TranslateService);
  private readonly service = inject(UsuariosContaService);

  grupos: GrupoAcessoConta[] = [];
  toke = this.tokenService.getToken();
  decode: any = jwtDecode(this.toke);

  header_txt = ['Home', 'Usuarios', 'Criar'];

  usuarioGeral: Usuarios = {
      status: true,
      nome: '',
      email: '',
      senha: '',
      sobrenome: '',
      nomeSocial: '',
      administrador: false,
      grupoAcesso: '',
    };
  usuarioGeralForm = this.fb.nonNullable.group({
      nome: ['', [Validators.required]],
      status: [true, [Validators.required]],
      email: ['', [Validators.required, Validators.email]],
      senha: ['', [Validators.required]],
      grupoAcesso: ['', [Validators.required]],
      sobrenome: [''],
      nomeSocial: [''],
    });

  usuarioCriado = this.translate.instant('Usuario_criado_com_sucesso');
  usuarioNovo = this.translate.instant('Novo_usuario');
  titulo = this.translate.instant('Usuarios');

  placeholderNome = this.translate.instant('Nome');
  placeholderSobrenome = this.translate.instant('Sobrenome');
  placeholderEmail = this.translate.instant('Email');
  placeholderSenha = this.translate.instant('senha');
  placeholderNomeSocial = this.translate.instant('Nome_social');

  ngOnInit(): void {
    this.findGruposAcessoParaUsuairo();
  }

  criar(): void {
    this.usuarioGeral.nome = this.usuarioGeralForm.get('nome')?.value;
    this.usuarioGeral.status = this.usuarioGeralForm.get('status')?.value;
    this.usuarioGeral.email = this.usuarioGeralForm.get('email')?.value;
    this.usuarioGeral.senha = this.usuarioGeralForm.get('senha')?.value;
    this.usuarioGeral.grupoAcesso = this.usuarioGeralForm.get('grupoAcesso')?.value;
    this.usuarioGeral.administrador = false;
    this.usuarioGeral.sobrenome = this.usuarioGeralForm.get('sobrenome')?.value;
    this.usuarioGeral.nomeSocial = this.usuarioGeralForm.get('nomeSocial')?.value;

    this.service.create(this.usuarioGeral).subscribe(
      resposta => {
        this.toastService.success(this.usuarioCriado, this.usuarioNovo);

        this.router.navigateByUrl('/conta/usuarios');
      },
      ex => {
        console.log(ex);
        // this.toastService.error(this.translate.instant(ex.error));
      }
    );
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
