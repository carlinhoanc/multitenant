import { Component, Inject, inject } from '@angular/core';
import { MAT_DIALOG_DATA, MatDialogRef, MatDialogModule } from '@angular/material/dialog';
import { TranslateModule, TranslateService } from '@ngx-translate/core';
import { MatCard, MatCardContent, MatCardModule } from "@angular/material/card";
import { FormsModule } from '@angular/forms';
import { MatButtonModule } from '@angular/material/button';
import { MatFormFieldModule } from '@angular/material/form-field';

@Component({
  selector: 'app-delete-usuario-admin-dialog',
  styles: [`
  .btn-acoes {button { &.delete { &.mat-mdc-raised-button:not(:disabled) { color: var(--mdc-protected-button-label-text-color, var(--mat-sys-error)); }}}
  .mat-mdc-button>.mat-icon,.mat-mdc-unelevated-button>.mat-icon,.mat-mdc-raised-button>.mat-icon,.mat-mdc-outlined-button>.mat-icon {margin: 0 auto;}}
  mat-card.mat-mdc-card.mdc-card.mat-mdc-card-outlined.mdc-card--outlined {height: 100%;margin: 0;padding: 0 20px;mat-card-content {padding-left: 0;padding-right: 0;
    .myInputs {  margin-bottom: 50px;}}}
`],
  template: `
    <mat-card>
      <div id="updateForm">
        <h1 id="deleteContactTitle">{{ 'CONFIRMACAO' | translate }}</h1>
        <form class="myform">
          <mat-card-content class="btn-acoes" >
            <div class="myInputs">
              {{ 'DESEJA_EXCLUIR_USUARIO' | translate }} <b>{{ data.nome }}</b>?
            </div>
            <button mat-flat-button class="m-r-4" (click)="onCancel()">{{ 'CANCELAR' | translate }}</button>
            <button mat-raised-button color="primary" (click)="onConfirm()">{{ 'EXCLUIR' | translate }}</button>
          </mat-card-content>
        </form>
      </div>
    </mat-card>
  `,
  imports: [MatDialogModule, TranslateModule, MatCard, MatCardContent, FormsModule, MatButtonModule, MatFormFieldModule, MatCardModule],
  standalone: true,
})
export class DeleteUsuarioContaDialogComponent {
  private readonly translate = inject(TranslateService);

  constructor(
    public dialogRef: MatDialogRef<DeleteUsuarioContaDialogComponent>,
    @Inject(MAT_DIALOG_DATA) public data: any
  ) {}

  onCancel(): void {
    this.dialogRef.close(false);
  }

  onConfirm(): void {
    this.dialogRef.close(true);
  }
}
