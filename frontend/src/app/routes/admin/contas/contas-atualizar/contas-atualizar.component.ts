import { Component, inject, OnInit } from '@angular/core';
import {
  FormControl,
  FormGroup,
  FormsModule,
  ReactiveFormsModule,
  Validators,
} from '@angular/forms';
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
import { Contas, ContasUp } from 'app/model/admin/contas';
import { ContasService } from 'app/services/admin/contas.service';
import { jwtDecode } from 'jwt-decode';
import { ToastrService } from 'ngx-toastr';

@Component({
  selector: 'app-contas-atualizar',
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
  templateUrl: './contas-atualizar.component.html',
  styleUrl: './contas-atualizar.component.scss',
})
export class ContasAtualizarComponent implements OnInit {
  private readonly router = inject(Router);
  private readonly route = inject(ActivatedRoute);
  private readonly tokenService = inject(TokenService);
  private readonly service = inject(ContasService);
  private readonly toastService = inject(ToastrService);

  header_txt = ['Home', 'Contas', 'Editar'];
  contaId: any;
  conta: Contas = {
    status: true,
    lixeira: false,
    nome: '',
    quantidadeUsuarios: '',
    email: '',
    criadoPor: '',
    dataAtivacao: '',
  };
  toke = this.tokenService.getToken();
  decode: any = jwtDecode(this.toke);
  placeholderNome = this.translate.instant('Nome_da_Contas');
  placeholderQtdUser = this.translate.instant('qtd_user_conta');
  placeholderEmail = this.translate.instant('Emai_conta');
  titulo = this.translate.instant('Contas');
  contaForm: any;

  constructor(private translate: TranslateService) {}

  ngOnInit(): void {
    this.contaId = this.route.snapshot.paramMap.get('id');
    this.findById();
    this.contaForm = new FormGroup({
      nome: new FormControl([this.conta.nome, [Validators.required]]),
      status: new FormControl([this.conta.status, [Validators.required]]),
      quantidadeUsuarios: new FormControl([this.conta.quantidadeUsuarios, [Validators.required]]),
      email: new FormControl([this.conta.email, [Validators.required, Validators.email]]),
      lixeira: new FormControl([this.conta.lixeira]),
      criadoPor: new FormControl({ value: this.conta.criadoPor, disabled: true }),
      dataAtivacao: new FormControl({value: this.conta?.dataAtivacao , disabled: true}),
    });
  }

  findById(): void {
    this.service.findById(this.contaId).subscribe(
      resposta => {
        if (resposta.lixeira == null) {
          resposta.lixeira = false;
        }
        this.conta = resposta;
      },
      ex => {
        this.toastService.error(ex.error.error);
      }
    );
  }

  atualizar(): void {

    const contaUp: ContasUp = {
      id: this.conta.id,
      status: this.conta.status,
      lixeira: this.conta.lixeira,
      nome: this.conta.nome,
      quantidadeUsuarios: this.conta.quantidadeUsuarios,
      email: this.conta.email,
      dataAtivacao: this.conta.dataAtivacao,
    };
    this.service.update(contaUp).subscribe(
      resposta => {
        this.toastService.success('Conta atualizada com sucesso', 'Atualizar conta');
        this.router.navigate(['contas']);
      },
      ex => {
        this.toastService.error(ex.error.error);
      }
    );
  }

  voltar(): void {
    this.router.navigateByUrl('contas');
  }

  eHAdmin(): boolean {
    if (this.decode?.scope === 'ADMIN') {
      return true;
    }
    return false;
  }

  public opstatus: any[] = [
    { value: true, title: this.translate.instant('Ativo') },
    { value: false, title: this.translate.instant('Inativo') },
  ];

  public oplixeira: any[] = [
    { value: true, title: this.translate.instant('Lixeira') },
    { value: false, title: this.translate.instant('Remover_lixeira') },
  ];
}
