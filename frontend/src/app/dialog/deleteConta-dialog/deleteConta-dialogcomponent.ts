import { Component, Inject, OnInit } from '@angular/core';
import { MAT_DIALOG_DATA, MatDialogRef } from '@angular/material/dialog';
import { Contas } from 'app/model/admin/contas';
import { ContasService } from 'app/services/admin/contas.service';
import { FormsModule } from '@angular/forms';
import { MatCardModule } from '@angular/material/card';
import { TranslateModule, TranslateService } from '@ngx-translate/core';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatButtonModule } from '@angular/material/button';

@Component({
  selector: 'app-deleteConta-dialog',
  imports: [FormsModule, MatButtonModule, MatFormFieldModule, TranslateModule, MatCardModule],
  templateUrl: './deleteConta-dialog.component.html',
  styleUrl: './deleteConta-dialogcomponent.scss',
})
export class DeleteContaDialogComponent implements OnInit{
  contasToDelete!: Contas;
  desativar!: boolean;
  txtFrase1 = this.translate.instant('DELETAR_CONTA_FRASE');
  txtFrase2 = this.translate.instant('Deseja relamente excluir essa conta??');
  txtFrase3 = this.translate.instant('DELETAR');

constructor(
    public dialogRef: MatDialogRef<DeleteContaDialogComponent>,
    private contasService: ContasService,
    private translate: TranslateService,
    @Inject(MAT_DIALOG_DATA) public data: Contas,
    @Inject(MAT_DIALOG_DATA) public desativa: any
  ) {
    this.desativar = desativa.desativar;
    this.contasToDelete = data;
  }

  ngOnInit(): void {
  if(this.desativar){
      this.txtFrase1 = this.translate.instant('DESATIVAR_CONTA_FRASE');
      this.txtFrase2 = this.translate.instant('Deseja relamente desativar essa conta??');
      this.txtFrase3 = this.translate.instant('DESATIVAR');
    }
  }

  onSubmit() {
    this.contasService.deleteConta(this.contasToDelete, this.desativar ).subscribe({
      next: data => {
        console.log(data);
      },
      error: err => {
        console.log(err);
      },
      complete: () => {
        console.log('Contas deleted successfully');
      },
    });
    this.dialogRef.close();
  }

  onNoClick(): void {
    this.dialogRef.close();
  }
}
