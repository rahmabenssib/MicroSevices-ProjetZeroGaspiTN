import { PercentPipe } from '@angular/common';
import { Component, inject, OnInit, signal } from '@angular/core';
import { errorMessage, Forecast, InsightApi } from '../core/insight-api';

@Component({
  selector: 'app-forecast-card',
  imports: [PercentPipe],
  template: `
    <h2>Prévision des invendus</h2>
    @if (forecast(); as f) {
      @if (f.method === 'NO_DATA') {
        <p class="muted">Pas encore d'historique pour ce jour de la semaine.</p>
      } @else {
        <p class="big">{{ f.expectedUnsold }} <small>paniers attendus aujourd'hui</small></p>
        <p class="muted">Confiance : {{ f.confidence | percent }}</p>
      }
    }
    @if (error()) {
      <p class="error" role="alert">{{ error() }}</p>
    }
    <button type="button" (click)="load()">Actualiser</button>
  `,
})
export class ForecastCard implements OnInit {
  private readonly api = inject(InsightApi);
  protected readonly forecast = signal<Forecast | null>(null);
  protected readonly error = signal('');

  ngOnInit() {
    this.load();
  }

  protected load() {
    this.error.set('');
    this.api.forecast().subscribe({
      next: (f) => this.forecast.set(f),
      error: (e) => {
        this.forecast.set(null);
        this.error.set(errorMessage(e));
      },
    });
  }
}
