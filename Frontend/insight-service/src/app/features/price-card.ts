import { DecimalPipe, PercentPipe } from '@angular/common';
import { Component, inject, signal } from '@angular/core';
import { errorMessage, InsightApi, PriceSuggestion } from '../core/insight-api';

@Component({
  selector: 'app-price-card',
  imports: [DecimalPipe, PercentPipe],
  template: `
    <h2>Prix suggéré</h2>
    <form (submit)="$event.preventDefault(); suggest(price.valueAsNumber, stock.valueAsNumber)">
      <label>Prix initial (DT)
        <input #price type="number" min="0.1" step="0.001" value="12" required />
      </label>
      <label>Paniers en stock
        <input #stock type="number" min="1" step="1" value="5" required />
      </label>
      <button type="submit">Calculer</button>
    </form>
    @if (suggestion(); as s) {
      <p class="big">{{ s.suggestedPrice | number: '1.3-3' }} <small>DT, soit -{{ s.discountRate | percent }}</small></p>
      <p class="muted">Calculé pour {{ s.hour }} h, {{ s.stockLevel }} en stock.</p>
    }
    @if (error()) {
      <p class="error" role="alert">{{ error() }}</p>
    }
  `,
})
export class PriceCard {
  private readonly api = inject(InsightApi);
  protected readonly suggestion = signal<PriceSuggestion | null>(null);
  protected readonly error = signal('');

  protected suggest(basePrice: number, stock: number) {
    this.suggestion.set(null);
    this.error.set('');
    if (!(basePrice > 0) || !(stock >= 1)) {
      this.error.set('Saisissez un prix et un stock valides.');
      return;
    }
    this.api.priceSuggestion(basePrice, stock).subscribe({
      next: (s) => this.suggestion.set(s),
      error: (e) => this.error.set(errorMessage(e)),
    });
  }
}
