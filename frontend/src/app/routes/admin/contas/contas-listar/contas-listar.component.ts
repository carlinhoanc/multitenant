import { Component, inject, OnInit, ViewChild, AfterViewInit } from '@angular/core';
import { FormBuilder, FormGroup, FormsModule, ReactiveFormsModule } from '@angular/forms';
import { MatButtonModule } from '@angular/material/button';
import { MatOptionModule } from '@angular/material/core';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatInputModule } from '@angular/material/input';
import { MatCardModule } from '@angular/material/card';
import { MatPaginator } from '@angular/material/paginator';
import { MatSort, MatSortModule } from '@angular/material/sort';
import { MatTableDataSource, MatTableModule } from '@angular/material/table';
import { MatPaginatorModule, PageEvent } from '@angular/material/paginator';
import { MatSelectModule } from '@angular/material/select';
import { MtxGridModule } from '@ng-matero/extensions/grid';
import { PageHeaderComponent } from '@shared';
import { ContasService } from 'app/services/admin/contas.service';
import { Router, RouterLink } from '@angular/router';
import { TranslateModule, TranslateService } from '@ngx-translate/core';
import { DatePipe } from '@angular/common';
import { MatProgressSpinnerModule } from '@angular/material/progress-spinner';
import { MatDialog } from '@angular/material/dialog';
import { MatIconModule } from '@angular/material/icon';
import { jwtDecode } from 'jwt-decode';
import { TokenService } from '@core';
import { DeleteContaDialogComponent } from 'app/dialog/deleteConta-dialog/deleteConta-dialogcomponent';
import { Page } from 'app/model/page';
import { debounceTime, distinctUntilChanged } from 'rxjs';
import { MatDatepickerModule } from '@angular/material/datepicker';
import { Contas } from 'app/model/admin/contas';

@Component({
  selector: 'app-contas-listar',
  templateUrl: './contas-listar.component.html',
  styleUrl: './contas-listar.component.scss',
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
  ],
  providers: [DatePipe],
})
export class ContasListarComponent implements OnInit, AfterViewInit {
  private readonly service = inject(ContasService);
  private readonly router = inject(Router);
  private readonly tokenService = inject(TokenService);

  toke = this.tokenService.getToken();
  decode: any = jwtDecode(this.toke);
  ativo = this.translate.instant('Ativo');
  inativo = this.translate.instant('Inativo');
  header_txt: string[] = ['Home', 'Contas', 'Listar'];
  dataSource = new MatTableDataSource<any>();
  contasDataArray: any = [];
  columnsToDisplay: string[] = [
    'id',
    'nome',
    'status',
    'dataAtivacao',
    'quantidadeUsuarios',
    'acoes',
  ];
  placeholderStatus = this.translate.instant('Status');
  placeholderConta = this.translate.instant('Conta');
  placeholderDataFim = this.translate.instant('DataFim');
  placeholderDataInicio = this.translate.instant('DataInicio');

  totalElements = 0;
  currentPage = 0;
  pageSize = 20;
  filtroForm: FormGroup;

  colunas: string[] = ['nome', 'status', 'dataAtivacao'];
  totalRegistros = 0;
  filtros: any[] = [];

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

  ngOnInit() {
    this.eHlixeira();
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

  ngAfterViewInit(): void {
    this.dataSource.paginator = this.paginator;
  }

  eHlixeira() {
    if (this.eHAdmin()) {
      this.columnsToDisplay = [
        'id',
        'nome',
        'lixeira',
        'status',
        'dataAtivacao',
        'quantidadeUsuarios',
        'acoes',
      ];
    }
  }

  loadItens(): void {

    const filtros = {
      nome: this.filtroForm.value.nome,
      status: this.filtroForm.value.status,
      dataInicio: this.filtroForm.value.dataInicio,
      dataFim: this.filtroForm.value.dataFim,
      page: this.currentPage,
      size: this.pageSize
    };

    this.service.findAll(filtros).subscribe({
      next: (data: Page<Contas>) => {
        this.dataSource.data = data.content;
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

  onPageChange(event: PageEvent): void {
    this.currentPage = event.pageIndex;
    this.pageSize = event.pageSize;
    this.loadItens();
  }

  resetFilters(): void {
    this.filtroForm.reset();
  }

  onDelete(conta: Contas, desativar: boolean): void {
    const dialogRef = this.dialog.open(DeleteContaDialogComponent, {
      height: '250px',
      width: '500px',
      data: { ...conta, desativar: desativar, title: 'Delete Conta' },
    });

    dialogRef.afterClosed().subscribe(result => {
      this.loadItens();
    });
  }

  atualizar(conta: Contas) {
    this.router.navigateByUrl('/contas/atualizar/' + conta.id);
  }

  ver(conta: Contas) {
    this.router.navigateByUrl('/contas/ver/' + conta.id);
  }

  eHAdmin(): boolean {
    if (this.decode?.scope === 'ADMIN') {
      return true;
    }
    return false;
  }
}
