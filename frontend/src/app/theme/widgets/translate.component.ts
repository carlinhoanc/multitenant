import { Component, inject, signal } from '@angular/core';
import { MatButtonModule } from '@angular/material/button';
import { DateAdapter, MAT_DATE_FORMATS, MAT_DATE_LOCALE, MatPseudoCheckbox } from '@angular/material/core';
import { MatDatepickerIntl } from '@angular/material/datepicker';
import { MatIconModule } from '@angular/material/icon';
import { MatMenuModule } from '@angular/material/menu';
import { SettingsService } from '@core';
import { TranslatePipe, TranslateService } from '@ngx-translate/core';
import { takeUntilDestroyed } from '@angular/core/rxjs-interop';
import { ptBR, enUS, Locale, es } from 'date-fns/locale';
import { DateFnsAdapter } from '@angular/material-date-fns-adapter';

const MY_DATE_FORMATS = {
  parse: {
    dateInput: 'dd/MM/yyyy',
  },
  display: {
    dateInput: 'dd/MM/yyyy',
    monthYearLabel: 'MMM嫄', // Ex: "Mai 2025" (dependerá do locale)
    dateA11yLabel: 'PP',
    monthYearA11yLabel: 'MMMM嫄',
  },
};

@Component({
  selector: 'app-translate',
  template: `
    <button mat-icon-button [matMenuTriggerFor]="menu">
      <mat-icon>translate</mat-icon>
    </button>

    <mat-menu #menu="matMenu">
      @for (lang of langs; track lang.value) {
        <button mat-menu-item (click)="changeLang(lang.value)">
          <span class="d-flex justify-content-between gap-8">
            {{ lang.name | translate }}
            @if (lang.value === options.language) {
              <mat-pseudo-checkbox state="checked" appearance="minimal" />
            }
          </span>
        </button>
      }
    </mat-menu>
  `,
  imports: [MatButtonModule, MatIconModule, MatMenuModule, MatPseudoCheckbox, TranslatePipe],
  providers: [
    { provide: DateAdapter, useClass: DateFnsAdapter },
    { provide: MAT_DATE_LOCALE, useValue: ptBR },
    { provide: MAT_DATE_FORMATS, useValue: MY_DATE_FORMATS },
  ],
})

export class TranslateComponent {
  private settings = inject(SettingsService);
  private readonly _locale = signal(inject<string>(MAT_DATE_LOCALE));
  private readonly _adapter = inject<DateAdapter<unknown, unknown>>(DateAdapter);
  private readonly _intl = inject(MatDatepickerIntl);
  private readonly translate = inject(TranslateService);

  options = this.settings.options;
  private dateFnsLocales: Record<string, Locale> = {
    'pt-BR': ptBR,
    'en-US': enUS,
    'es': es,
  };

  langs = [
    { value: 'pt-BR', name: 'pt_br' },
    { value: 'en-US', name: 'en_us' },
    // { value: 'es', name: 'es' },
  ];

  constructor() {
    this.translate.onLangChange
      .pipe(takeUntilDestroyed())
      .subscribe(event => {
        this.updateDatepickerIntl();
        const newLocale = this.dateFnsLocales[event.lang];
        if (newLocale) {
          this._adapter.setLocale(newLocale);
          this._locale.set(event.lang);
        } else {
          console.warn(`Locale para "${event.lang}" não encontrado no mapeamento dateFnsLocales.`);
        }
      });

    this.updateDatepickerIntl();
    const initialLocale = this.dateFnsLocales[this.options.language];
    if (initialLocale) {
      this._adapter.setLocale(initialLocale);
    } else {
      console.warn(
        `Locale inicial para "${this.options.language}" não encontrado no mapeamento dateFnsLocales.`
      );
    }
  }

  changeLang(lang: string) {
    this.settings.setLanguage(lang);
    this.translate.use(lang);
  }

  private updateDatepickerIntl() {
    this._intl.calendarLabel = this.translate.instant('datepicker.calendarLabel');
    this._intl.nextMonthLabel = this.translate.instant('datepicker.nextMonthLabel');
    this._intl.nextYearLabel = this.translate.instant('datepicker.nextYearLabel');
    this._intl.nextMultiYearLabel = this.translate.instant('datepicker.nextMultiYearLabel');
    this._intl.switchToMonthViewLabel = this.translate.instant('datepicker.switchToMonthViewLabel');
    this._intl.switchToMultiYearViewLabel = this.translate.instant(
      'datepicker.switchToMultiYearViewLabel'
    );
    this._intl.formatYearRange = (start: string, end: string) =>
      this.translate.instant('datepicker.yearRange', { start, end });
    this._intl.changes.next();
  }
}
