import { DatePipe } from '@angular/common';
import { Component, inject, ViewChild, OnInit, AfterViewInit } from '@angular/core';
import { FormBuilder, FormGroup, FormsModule, ReactiveFormsModule } from '@angular/forms';
import { MatButtonModule } from '@angular/material/button';
import { MatCardModule } from '@angular/material/card';
import { MatOptionModule } from '@angular/material/core';
import { MatDatepickerModule } from '@angular/material/datepicker';
import { MatDialog } from '@angular/material/dialog';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatIconModule } from '@angular/material/icon';
import { MatInputModule } from '@angular/material/input';
import { MatPaginator, MatPaginatorModule, PageEvent } from '@angular/material/paginator';
import { MatProgressSpinnerModule } from '@angular/material/progress-spinner';
import { MatSelectModule } from '@angular/material/select';
import { MatSort, MatSortModule } from '@angular/material/sort';
import { MatTableDataSource, MatTableModule } from '@angular/material/table';
import { Router, RouterLink } from '@angular/router';
import { TokenService } from '@core';
import { MtxGridModule } from '@ng-matero/extensions/grid';
import { TranslateModule, TranslateService } from '@ngx-translate/core';
import { PageHeaderComponent } from '@shared';
import { DeleteUsuarioContaDialogComponent } from 'app/dialog/deleteUsuarioAdmin-dialogcomponent';
import { FiltroPermissao } from 'app/model/conta/permissao';
import { UsuariosConta } from 'app/model/conta/usuariosConta';
import { Page } from 'app/model/page';
import { UsuariosContaService } from 'app/services/conta/usuariosConta.service';
import PermissaoValidator from 'app/utils/permissao.validator';
import { jwtDecode } from 'jwt-decode';
import { combineLatest, debounceTime, distinctUntilChanged, Observable } from 'rxjs';
import { map } from 'rxjs/operators';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-usuarios-listar',
  templateUrl: './usuarios-listar.component.html',
  styleUrl: './usuarios-listar.component.scss',
  imports: [
    FormsModule,
    MatButtonModule,
    MatFormFieldModule,
    MtxGridModule,
    MatInputModule,
    MatOptionModule,
    MatSelectModule,
    PageHeaderComponent,
    RouterLink,
    TranslateModule,
    MatCardModule,
    MatPaginator,
    MatSort,
    MatTableModule,
    MatProgressSpinnerModule,
    MatSortModule,
    DatePipe,
    MatIconModule,
    MatPaginatorModule,
    MatDatepickerModule,
    ReactiveFormsModule,
    CommonModule,
  ],
  providers: [DatePipe],
})
export class UsuariosListarComponent implements OnInit, AfterViewInit {
  private readonly service = inject(UsuariosContaService);
  private readonly router = inject(Router);
  private readonly tokenService = inject(TokenService);
  private readonly permissao = inject(PermissaoValidator);

  toke = this.tokenService.getToken();
  decode: any = jwtDecode(this.toke);
  ativo = this.translate.instant('Ativo');
  inativo = this.translate.instant('Inativo');
  header_txt: string[] = ['Home', 'Usuarios', 'Listar'];
  dataSource = new MatTableDataSource<UsuariosConta>();
  usuariosDataArray: any = [];
  columnsToDisplay: string[] = ['id', 'nomeCompleto', 'dataAtivacao', 'status', 'acoes'];

  placeholderStatus = this.translate.instant('Status');
  placeholderNome = this.translate.instant('Nome');
  placeholderDataFim = this.translate.instant('DataFim');
  placeholderDataInicio = this.translate.instant('DataInicio');

  totalElements = 0;
  currentPage = 0;
  pageSize = 5;
  filtroForm: FormGroup;

  colunas: string[] = ['nome', 'status', 'dataAtivacao'];
  totalRegistros = 0;
  filtros: any[] = [];
  filtroPermissao: FiltroPermissao = {};

  @ViewChild(MatPaginator) paginator!: MatPaginator;
  @ViewChild(MatSort) sort!: MatSort;

  constructor(
    private dialog: MatDialog,
    private fb: FormBuilder,
    private translate: TranslateService,
    private datePipe: DatePipe
  ) {
    this.filtroForm = this.fb.group({
      nome: [''],
      status: [''],
      dataInicio: [null],
      dataFim: [null],
    });
  }

  verUsuariosInativos$!: Observable<boolean>;
  criarUsuario$!: Observable<boolean>;
  editarUsuario$!: Observable<boolean>;
  excluirUsuario$!: Observable<boolean>;
  verUsuario$!: Observable<boolean>;
  podeCriar$!: Observable<boolean>;

  ngAfterViewInit(): void {
    this.dataSource.paginator = this.paginator;
  }

  ngOnInit() {

    this.criarUsuario$ = this.permissao.permissaoComponente('usuarios', 'criar');
    this.verUsuariosInativos$ = this.permissao.permissaoComponente('usuarios_inativos', 'ver');
    this.editarUsuario$ = this.permissao.permissaoComponente('usuarios', 'atualizar');
    this.excluirUsuario$ = this.permissao.permissaoComponente('usuarios', 'excluir');
    this.verUsuario$ = this.permissao.permissaoComponente('usuarios', 'ver');
    this.podeCriar$ = this.service.poderCriar();
    this.filtroForm.valueChanges
      .pipe(
        debounceTime(300),
        distinctUntilChanged((prev, curr) => JSON.stringify(prev) === JSON.stringify(curr))
      )
      .subscribe(() => {
        this.currentPage = 0;
        this.loadItens();
      });
    this.loadItens();
  }

  loadItens(): void {
    const filtros = {
      nome: this.filtroForm.value.nome,
      status: this.filtroForm.value.status,
      dataInicio: this.filtroForm.value.dataInicio,
      dataFim: this.filtroForm.value.dataFim,
      page: this.currentPage,
      size: this.pageSize,
    };

    this.service.findAll(filtros).subscribe({
      next: (data: Page<UsuariosConta>) => {
        this.dataSource.data = data.content.map((usuarioConta: UsuariosConta) => ({
          ...usuarioConta,
          ativo: usuarioConta.status ?? '',
        })) as UsuariosConta[];

        this.totalElements = data.totalElements;
        this.pageSize = data.size;
        this.currentPage = data.number;
      },
      error: err => {
        console.log(err);

      },
      complete: () => {
        this.dataSource.paginator = this.paginator;
        this.dataSource.sort = this.sort;
      },
    });
  }

  poderCriar(): Observable<boolean> {
    return this.service.poderCriar();
  }

  resetFilters(): void {
    this.filtroForm.reset();
  }

  onPageChange(event: PageEvent): void {

    this.currentPage = event.pageIndex;
    this.pageSize = event.pageSize;
    this.loadItens();
  }

   onDelete(usuario: UsuariosConta) {

      const dialogRef = this.dialog.open(DeleteUsuarioContaDialogComponent, {
        width: '500px',
        data: { id: usuario.id, nome: usuario.nome + " :: " + usuario.email   } // passa infos pro dialog
      });

      dialogRef.afterClosed().subscribe(result => {
        if (result) {
          this.service.delete(usuario).subscribe({
            next: () => {
              this.loadItens();
            },
            error: (err: any) => {
              console.error('Erro ao excluir usuário', err);
            }
          });
        }
      });
    }

  atualizar(usuario: UsuariosConta) {
    this.router.navigateByUrl('/conta/usuarios/atualizar/' + usuario.id);
  }

  ver(usuario: UsuariosConta) {
    this.router.navigateByUrl('/conta/usuarios/ver/' + usuario.id);
  }

  eHAdmin(): boolean {
    if (this.decode?.scope === 'ADMIN') {
      return true;
    }
    return false;
  }
}
