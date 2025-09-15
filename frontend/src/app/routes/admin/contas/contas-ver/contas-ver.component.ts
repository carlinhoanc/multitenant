import { NgFor } from '@angular/common';
import { Component, inject, OnInit } from '@angular/core';
import {
  FormBuilder,
  FormControl,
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
import { Contas } from 'app/model/admin/contas';
import { ContasService } from 'app/services/admin/contas.service';
import { jwtDecode } from 'jwt-decode';
import { ToastrService } from 'ngx-toastr';

@Component({
  selector: 'app-contas-ver',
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
  templateUrl: './contas-ver.component.html',
  styleUrl: './contas-ver.component.scss',
})
export class ContasVerComponent implements OnInit {
  private readonly router = inject(Router);
  private readonly route = inject(ActivatedRoute);
  private readonly fb = inject(FormBuilder);
  private readonly tokenService = inject(TokenService);
  private readonly service = inject(ContasService);
  private readonly toastService = inject(ToastrService);

  public opstatus: any[] = [
    { value: true, title: this.translate.instant('Ativo') },
    { value: false, title: this.translate.instant('Inativo') },
  ];

  public oplixeira: any[] = [
    { value: true, title: this.translate.instant('Lixeira') },
    { value: false, title: this.translate.instant('Remover_lixeira') },
  ];

  header_txt = ['Home', 'Contas', 'Criar'];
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
  titulo = this.translate.instant('Contas');

  nome: FormControl = new FormControl(null, [Validators.required]);
  status: FormControl = new FormControl(null, [Validators.required]);
  quantidadeUsuarios: FormControl = new FormControl(null, [Validators.required]);
  email: FormControl = new FormControl(null, [Validators.required]);
  lixeira: FormControl = new FormControl(null);
  criadoPor: FormControl = new FormControl(null);
  dataAtivacao: FormControl = new FormControl(null);

  constructor(private translate: TranslateService) {}

  ngOnInit(): void {
    this.conta.id = this.route.snapshot.paramMap.get('id');
    this.findById();
    this.nome = new FormControl(this.conta.nome, [Validators.required]);
    this.status = new FormControl(this.conta.status, [Validators.required]);
    this.quantidadeUsuarios = new FormControl(this.conta.quantidadeUsuarios, [Validators.required]);
    this.email = new FormControl(this.conta.email, [Validators.required]);
    this.lixeira = new FormControl(this.conta.lixeira);
    this.criadoPor = new FormControl(this.conta.criadoPor);
    this.dataAtivacao = new FormControl({value: this.conta?.dataAtivacao , disabled: true});
  }

  findById(): void {
    this.service.findById(this.conta.id).subscribe(
      resposta => {
        this.conta = resposta;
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
}
