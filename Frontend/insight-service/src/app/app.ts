import { Component, computed, inject, isDevMode, signal } from '@angular/core';
import { Role, Session } from './core/session';
import { DemoData } from './features/demo-data';
import { ForecastCard } from './features/forecast-card';
import { ImpactCard } from './features/impact-card';
import { PriceCard } from './features/price-card';
import { ReminderCard } from './features/reminder-card';
import { SalesCard } from './features/sales-card';

@Component({
  selector: 'app-root',
  imports: [DemoData, ForecastCard, ImpactCard, PriceCard, ReminderCard, SalesCard],
  templateUrl: './app.html',
})
export class App {
  protected readonly session = inject(Session);
  protected readonly devMode = isDevMode();
  private readonly cardsVersion = signal(0);
  private readonly salesVersion = signal(0);

  /** Change quand l'identite ou les donnees changent : les cartes sont alors recreees. */
  protected readonly viewKey = computed(
    () => `${this.session.userId()}|${this.session.role()}|${this.cardsVersion()}`,
  );

  /** La liste des ventes se recharge sans etre recreee. */
  protected readonly salesKey = computed(
    () => `${this.session.userId()}|${this.session.role()}|${this.salesVersion()}`,
  );

  protected setRole(role: string) {
    this.session.role.set(role as Role);
  }

  /** Une vente a ete ajoutee, modifiee ou supprimee : recalculer les indicateurs. */
  protected reloadCards() {
    this.cardsVersion.update((v) => v + 1);
  }

  /** Des donnees de demonstration sont arrivees : tout recharger. */
  protected reload() {
    this.reloadCards();
    this.salesVersion.update((v) => v + 1);
  }
}
