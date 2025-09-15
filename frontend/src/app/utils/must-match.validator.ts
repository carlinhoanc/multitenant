import { AbstractControl, ValidationErrors, ValidatorFn } from '@angular/forms';

export function mustMatch(controlName: string, matchingControlName: string): ValidatorFn {
  return (formGroup: AbstractControl): ValidationErrors | null => {
    const control = formGroup.get(controlName);
    const matchingControl = formGroup.get(matchingControlName);

    if (!control || !matchingControl) return null;

    // Se já existem outros erros que não sejam mustMatch, não sobrescreve
    if (matchingControl.errors && !matchingControl.errors['mustMatch']) {
      return null;
    }

    const controlValue = control.value;
    const matchingValue = matchingControl.value;

    // Ajuste para null, undefined ou string vazia
    const isEmpty = (val: any) => val == null || (typeof val === 'string' && val.trim() === '');

    if (isEmpty(controlValue) && isEmpty(matchingValue)) {
      matchingControl.setErrors(null);
      return null;
    }

    if (controlValue !== matchingValue) {
      matchingControl.setErrors({ mustMatch: true });
    } else {
      matchingControl.setErrors(null);
    }

    return null;
  };
}
