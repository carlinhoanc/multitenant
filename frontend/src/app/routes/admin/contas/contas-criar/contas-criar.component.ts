import { Component, inject, OnInit } from '@angular/core';
import { FormBuilder, FormsModule, ReactiveFormsModule, Validators } from '@angular/forms';
import { MatButtonModule } from '@angular/material/button';
import { MatCardModule } from '@angular/material/card';
import { MatOptionModule } from '@angular/material/core';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatInputModule } from '@angular/material/input';
import { MatSelectModule } from '@angular/material/select';
import { Router } from '@angular/router';
import { TranslateModule, TranslateService } from '@ngx-translate/core';
import { PageHeaderComponent } from '@shared';
import { ContasService } from 'app/services/admin/contas.service';
import { ToastrService } from 'ngx-toastr';
import { jwtDecode } from 'jwt-decode';
import { TokenService } from '@core';
import { Contas } from 'app/model/admin/contas';

@Component({
  selector: 'app-contas-criar',
  templateUrl: './contas-criar.component.html',
  styleUrl: './contas-criar.component.scss',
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
})
export class ContasCriarComponent implements OnInit {
  private readonly router = inject(Router);
  private readonly fb = inject(FormBuilder);
  private readonly tokenService = inject(TokenService);

  constructor(
    private contasService: ContasService,
    private toastService: ToastrService,
    private translate: TranslateService
  ) {}

  header_txt = ['Home', 'Contas', 'Criar'];

  conta: Contas = {
    status: true,
    lixeira: true,
    nome: '',
    quantidadeUsuarios: '',
    email: '',
  };
  toke = this.tokenService.getToken();
  decode:any = jwtDecode(this.toke);

  eHAdmin() : boolean{
    if(this.decode?.scope === 'ADMIN') {
      return true;
    }
    return false;
  }

  contaForm = this.fb.nonNullable.group({
    nome: ['', [Validators.required]],
    status: [ null, [Validators.required]],
    quantidadeUsuarios: ['', [Validators.required]],
    email: ['', [Validators.required, Validators.email]],
    lixeira: ['', ],
  });

  contaCriada = this.translate.instant('Conta_criada_com_sucesso');
  contaNova = this.translate.instant('Nova_conta');
  titulo = this.translate.instant('Contas');

  placeholderNome = this.translate.instant('Nome_da_Contas');
  placeholderQtdUser = this.translate.instant('qtd_user_conta');
  placeholderEmail = this.translate.instant('Emai_conta');

  ngOnInit(): void {}

  voltar(): void {
    this.router.navigateByUrl('contas');
  }

  criar(): void {

    this.conta.email = this.contaForm.get('email')?.value;
    this.conta.nome = this.contaForm.get('nome')?.value;
    this.conta.quantidadeUsuarios = this.contaForm.get('quantidadeUsuarios')?.value;
    this.conta.status = this.contaForm.get('status')?.value;

    this.contasService.create(this.conta).subscribe(
      resposta => {
        this.toastService.success(this.contaCriada, this.contaNova);
        this.router.navigate(['contas']);
      },
      ex => {
        console.log(ex);
        // this.toastService.error(this.translate.instant(ex.error));
      }
    );
  }
}
