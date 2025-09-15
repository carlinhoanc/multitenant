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
import { DeleteUsuarioAdminDialogComponent } from 'app/dialog/deleteUsuarioAdmin-dialog/deleteUsuarioAdmin-dialogcomponent';
import { Usuarios } from 'app/model/admin/usuarios';
import { Page } from 'app/model/page';
import { UsuariosAdminService } from 'app/services/admin/usuariosAdmin.service';
import { jwtDecode } from 'jwt-decode';
import { debounceTime, distinctUntilChanged } from 'rxjs';

@Component({
  selector: 'app-usuarios-admin-listar',
  templateUrl: './usuarios-admin-listar.component.html',
  styleUrl: './usuarios-admin-listar.component.scss',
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
export class UsuariosAdminListarComponent implements OnInit, AfterViewInit {
  private readonly service = inject(UsuariosAdminService);
  private readonly router = inject(Router);
  private readonly tokenService = inject(TokenService);

  toke = this.tokenService.getToken();
  decode: any = jwtDecode(this.toke);
  ativo = this.translate.instant('Ativo');
  inativo = this.translate.instant('Inativo');
  header_txt: string[] = ['Home', 'Usuarios', 'Listar'];
  dataSource = new MatTableDataSource<Usuarios>();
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
      next: (data: Page<Usuarios>) => {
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

  ngAfterViewInit(): void {
    this.dataSource.paginator = this.paginator;
  }

  resetFilters(): void {
    this.filtroForm.reset();
  }

  onPageChange(event: PageEvent): void {
    this.currentPage = event.pageIndex;
    this.pageSize = event.pageSize;
    this.loadItens();
  }

  onDelete(usuario: Usuarios) {
    console.log(usuario);
    const dialogRef = this.dialog.open(DeleteUsuarioAdminDialogComponent, {
      height: '250px',
      width: '500px',
      data: usuario,
    });

    dialogRef.afterClosed().subscribe(result => {
      this.loadItens();
    });
  }

  atualizar(usuario: Usuarios) {
    this.router.navigateByUrl('/usuariosAdmin/atualizar/' + usuario.id);
  }

  ver(usuario: Usuarios) {
    this.router.navigateByUrl('/usuariosAdmin/ver/' + usuario.id);
  }

  eHAdmin(): boolean {
    if (this.decode?.scope === 'ADMIN') {
      return true;
    }
    return false;
  }
}
