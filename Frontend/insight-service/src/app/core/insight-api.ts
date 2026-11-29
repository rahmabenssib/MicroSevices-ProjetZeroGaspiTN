import { HttpClient, HttpErrorResponse } from '@angular/common/http';
import { inject, Injectable } from '@angular/core';

export interface Forecast {
  date: string;
  expectedUnsold: number;
  confidence: number;
  method: string;
}

export interface PriceSuggestion {
  basePrice: number;
  suggestedPrice: number;
  discountRate: number;
  hour: number;
  stockLevel: number;
}

export interface Impact {
  period: string;
  basketsSold: number;
  kgSaved: number;
  dinarsRecovered: number;
}

export interface ReminderSetting {
  time: string;
  enabled: boolean;
  lastSentAt: string | null;
}

export interface SalesEvent {
  eventName: 'OfferPublished' | 'PickupConfirmed' | 'ReservationExpired';
  sellerId: string;
  offerId: string;
  category: string;
  quantity: number;
  amount?: number;
  weightKg?: number;
  occurredAt: string;
}

export type SalesEventType = 'PUBLISHED' | 'SOLD' | 'EXPIRED';

export interface SalesRecord {
  time: string;
  eventType: SalesEventType;
  offerId: string;
  category: string | null;
  quantity: number;
  amount: number | null;
  weightKg: number | null;
}

export interface Sale extends SalesRecord {
  id: string;
}

export interface SalesPage {
  items: Sale[];
  page: number;
  size: number;
  total: number;
}

@Injectable({ providedIn: 'root' })
export class InsightApi {
  private readonly http = inject(HttpClient);
  private readonly base = '/api/v1/insights';

  forecast() {
    return this.http.get<Forecast>(`${this.base}/forecast`);
  }

  priceSuggestion(basePrice: number, stock: number) {
    return this.http.get<PriceSuggestion>(`${this.base}/price-suggestion`, {
      params: { basePrice, stock },
    });
  }

  impact(period: string) {
    return this.http.get<Impact>(`${this.base}/impact`, { params: { period } });
  }

  reminder() {
    return this.http.get<ReminderSetting>(`${this.base}/reminder-settings`);
  }

  saveReminder(time: string, enabled: boolean) {
    return this.http.put<ReminderSetting>(`${this.base}/reminder-settings`, { time, enabled });
  }

  sendEvent(event: SalesEvent) {
    return this.http.post<void>(`${this.base}/events`, event);
  }

  sales(page: number, size: number) {
    return this.http.get<SalesPage>(`${this.base}/sales`, { params: { page, size } });
  }

  createSale(record: SalesRecord) {
    return this.http.post<Sale>(`${this.base}/sales`, record);
  }

  updateSale(id: string, record: SalesRecord) {
    return this.http.put<Sale>(`${this.base}/sales/${id}`, record);
  }

  deleteSale(id: string) {
    return this.http.delete<void>(`${this.base}/sales/${id}`);
  }
}

export function errorMessage(error: HttpErrorResponse): string {
  switch (error.status) {
    case 400:
      return 'Valeurs invalides.';
    case 401:
      return 'Vous devez être connecté.';
    case 403:
      return 'Votre rôle ne permet pas cette action.';
    case 404:
      return 'Élément introuvable.';
    default:
      return 'Service indisponible. Vérifiez que insight-service tourne sur le port 8085.';
  }
}
