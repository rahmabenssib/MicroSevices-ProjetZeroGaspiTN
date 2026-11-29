import { Component, inject, output, signal } from '@angular/core';
import { concat, last } from 'rxjs';
import { errorMessage, InsightApi, SalesEvent } from '../core/insight-api';
import { Session } from '../core/session';

/** Outil de developpement : remplace le broker en envoyant 4 semaines d'evenements fictifs. */
@Component({
  selector: 'app-demo-data',
  template: `
    <p class="muted">
      Développement : aucun broker n'est configuré. Ce bouton envoie des ventes fictives sur les
      4 dernières semaines pour le vendeur sélectionné (chaque clic les ajoute à nouveau).
    </p>
    <button type="button" class="secondary" [disabled]="busy()" (click)="generate()">
      Générer des données de démonstration
    </button>
    @if (error()) {
      <p class="error" role="alert">{{ error() }}</p>
    }
  `,
})
export class DemoData {
  private readonly api = inject(InsightApi);
  private readonly session = inject(Session);
  readonly generated = output<void>();
  protected readonly busy = signal(false);
  protected readonly error = signal('');

  protected generate() {
    this.busy.set(true);
    this.error.set('');
    const sellerId = this.session.userId();
    const events: SalesEvent[] = [];
    // Invendus par semaine : 4, 5, 6, 5 (de la plus recente a la plus ancienne).
    [6, 5, 4, 5].forEach((sold, index) => {
      const at = (hour: number) => {
        const day = new Date();
        day.setDate(day.getDate() - 7 * (index + 1));
        day.setHours(hour, 0, 0, 0);
        return day.toISOString();
      };
      const common = { sellerId, offerId: `demo-${index + 1}`, category: 'boulangerie' };
      events.push({ ...common, eventName: 'OfferPublished', quantity: 10, occurredAt: at(12) });
      events.push({
        ...common,
        eventName: 'PickupConfirmed',
        quantity: sold,
        amount: sold * 4,
        weightKg: sold * 1.2,
        occurredAt: at(17),
      });
    });

    concat(...events.map((event) => this.api.sendEvent(event)))
      .pipe(last())
      .subscribe({
        next: () => {
          this.busy.set(false);
          this.generated.emit();
        },
        error: (e) => {
          this.busy.set(false);
          this.error.set(errorMessage(e));
        },
      });
  }
}
