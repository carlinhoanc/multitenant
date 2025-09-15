import { Component, Inject } from '@angular/core';
import { MAT_DIALOG_DATA, MatDialogRef } from '@angular/material/dialog';
import { FormsModule } from '@angular/forms';
import { MatCardModule } from '@angular/material/card';
import { TranslateModule, TranslateService } from '@ngx-translate/core';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatButtonModule } from '@angular/material/button';
import { UsuariosAdminService } from 'app/services/admin/usuariosAdmin.service';
import { Usuarios } from 'app/model/admin/usuarios';

@Component({
  selector: 'app-deleteUsuarioAdmin-dialog',
  imports: [FormsModule, MatButtonModule, MatFormFieldModule, TranslateModule, MatCardModule],
  templateUrl: './deleteUsuarioAdmin-dialog.component.html',
  styleUrl: './deleteUsuarioAdmin-dialogcomponent.scss',
})
export class DeleteUsuarioAdminDialogComponent {
  usuarioToDelete!: Usuarios;

  constructor(
    public dialogRef: MatDialogRef<DeleteUsuarioAdminDialogComponent>,
    private usuariosAdminService: UsuariosAdminService,
    private translate: TranslateService,
    @Inject(MAT_DIALOG_DATA) public data: Usuarios
  ) {
    this.usuarioToDelete = data;
  }

  onSubmit() {
    this.usuariosAdminService.deleteUsuarioAdmin(this.usuarioToDelete).subscribe({
      next: data => {
        console.log(data);
      },
      error: err => {
        console.log(err);
      },
      complete: () => {
        console.log('Usuario deleted successfully');
      },
    });
    this.dialogRef.close();
  }

  onNoClick(): void {
    this.dialogRef.close();
  }
}
