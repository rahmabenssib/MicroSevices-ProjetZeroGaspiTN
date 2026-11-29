import { DatePipe, DecimalPipe } from '@angular/common';
import { Component, inject, input, OnChanges, output, signal } from '@angular/core';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { errorMessage, InsightApi, Sale, SalesEventType, SalesRecord } from '../core/insight-api';

const PAGE_SIZE = 10;

/** Format attendu par <input type="datetime-local">, en heure locale. */
function toLocalInput(date: Date): string {
  const local = new Date(date.getTime() - date.getTimezoneOffset() * 60_000);
  return local.toISOString().slice(0, 16);
}

@Component({
  selector: 'app-sales-card',
  imports: [DatePipe, DecimalPipe, ReactiveFormsModule],
  templateUrl: './sales-card.html',
})
export class SalesCard implements OnChanges {
  private readonly api = inject(InsightApi);
  private readonly builder = inject(FormBuilder);

  /** Change quand les donnees ou le vendeur changent : la liste est alors rechargee. */
  readonly refresh = input('');
  readonly changed = output<void>();

  protected readonly labels: Record<SalesEventType, string> = {
    PUBLISHED: 'Publié',
    SOLD: 'Vendu',
    EXPIRED: 'Expiré',
  };

  protected readonly items = signal<Sale[]>([]);
  protected readonly total = signal(0);
  protected readonly page = signal(0);
  protected readonly editingId = signal<string | null>(null);
  protected readonly confirmingId = signal<string | null>(null);
  protected readonly formOpen = signal(false);
  protected readonly busy = signal(false);
  protected readonly error = signal('');
  protected readonly message = signal('');

  protected readonly form = this.builder.group({
    time: ['', Validators.required],
    eventType: ['SOLD' as SalesEventType, Validators.required],
    offerId: ['', [Validators.required, Validators.pattern(/.*\S.*/), Validators.maxLength(64)]],
    category: ['', Validators.maxLength(64)],
    quantity: [
      1 as number | null,
      [Validators.required, Validators.min(1), Validators.max(10000), Validators.pattern(/^\d+$/)],
    ],
    amount: [null as number | null, Validators.min(0)],
    weightKg: [null as number | null, Validators.min(0)],
  });

  ngOnChanges() {
    this.close();
    this.page.set(0);
    this.message.set('');
    this.load();
  }

  protected pageCount() {
    return Math.max(1, Math.ceil(this.total() / PAGE_SIZE));
  }

  protected goTo(page: number) {
    this.page.set(page);
    this.confirmingId.set(null);
    this.load();
  }

  protected startCreate() {
    this.editingId.set(null);
    this.form.reset({ time: toLocalInput(new Date()), eventType: 'SOLD', quantity: 1 });
    this.open();
  }

  protected startEdit(sale: Sale) {
    this.editingId.set(sale.id);
    this.form.reset({
      time: toLocalInput(new Date(sale.time)),
      eventType: sale.eventType,
      offerId: sale.offerId,
      category: sale.category ?? '',
      quantity: sale.quantity,
      amount: sale.amount,
      weightKg: sale.weightKg,
    });
    this.open();
  }

  protected close() {
    this.formOpen.set(false);
    this.editingId.set(null);
    this.confirmingId.set(null);
  }

  protected save() {
    this.message.set('');
    this.error.set('');
    if (this.form.invalid) {
      this.form.markAllAsTouched();
      this.error.set('Vérifiez la date, la référence de l’offre et la quantité.');
      return;
    }
    const value = this.form.getRawValue();
    const record: SalesRecord = {
      time: new Date(value.time!).toISOString(),
      eventType: value.eventType!,
      offerId: value.offerId!.trim(),
      category: value.category?.trim() || null,
      quantity: value.quantity!,
      amount: value.amount,
      weightKg: value.weightKg,
    };
    const id = this.editingId();
    this.busy.set(true);
    (id ? this.api.updateSale(id, record) : this.api.createSale(record)).subscribe({
      next: () => this.done(id ? 'Vente modifiée.' : 'Vente ajoutée.'),
      error: (e) => this.fail(e),
    });
  }

  protected remove(sale: Sale) {
    this.message.set('');
    this.error.set('');
    this.busy.set(true);
    this.api.deleteSale(sale.id).subscribe({
      next: () => {
        // Dernier element de la page supprime : revenir a la page precedente.
        if (this.items().length === 1 && this.page() > 0) {
          this.page.update((p) => p - 1);
        }
        this.done('Vente supprimée.');
      },
      error: (e) => this.fail(e),
    });
  }

  private open() {
    this.confirmingId.set(null);
    this.message.set('');
    this.error.set('');
    this.formOpen.set(true);
  }

  private done(message: string) {
    this.busy.set(false);
    this.close();
    this.message.set(message);
    this.load();
    this.changed.emit();
  }

  private fail(error: Parameters<typeof errorMessage>[0]) {
    this.busy.set(false);
    this.error.set(errorMessage(error));
  }

  private load() {
    this.api.sales(this.page(), PAGE_SIZE).subscribe({
      next: (result) => {
        this.items.set(result.items);
        this.total.set(result.total);
      },
      error: (e) => {
        this.items.set([]);
        this.total.set(0);
        this.error.set(errorMessage(e));
      },
    });
  }
}
