import { DecimalPipe } from '@angular/common';
import { Component, inject, OnInit, signal } from '@angular/core';
import { errorMessage, Impact, InsightApi } from '../core/insight-api';

function currentMonth(): string {
  const now = new Date();
  return `${now.getFullYear()}-${String(now.getMonth() + 1).padStart(2, '0')}`;
}

@Component({
  selector: 'app-impact-card',
  imports: [DecimalPipe],
  template: `
    <h2>Bilan d'impact</h2>
    <label>Mois
      <input #month type="month" [value]="period()" (change)="load(month.value)" />
    </label>
    @if (impact(); as i) {
      <dl>
        <div><dt>Paniers vendus</dt><dd>{{ i.basketsSold }}</dd></div>
        <div><dt>Kilos sauvés</dt><dd>{{ i.kgSaved | number: '1.0-1' }}</dd></div>
        <div><dt>Dinars récupérés</dt><dd>{{ i.dinarsRecovered | number: '1.3-3' }}</dd></div>
      </dl>
    }
    @if (error()) {
      <p class="error" role="alert">{{ error() }}</p>
    }
  `,
})
export class ImpactCard implements OnInit {
  private readonly api = inject(InsightApi);
  protected readonly period = signal(currentMonth());
  protected readonly impact = signal<Impact | null>(null);
  protected readonly error = signal('');

  ngOnInit() {
    this.load(this.period());
  }

  protected load(period: string) {
    if (!period) {
      return;
    }
    this.period.set(period);
    this.error.set('');
    this.api.impact(period).subscribe({
      next: (i) => this.impact.set(i),
      error: (e) => {
        this.impact.set(null);
        this.error.set(errorMessage(e));
      },
    });
  }
}
