import { Component, inject, OnInit, signal } from '@angular/core';
import { errorMessage, InsightApi, ReminderSetting } from '../core/insight-api';

@Component({
  selector: 'app-reminder-card',
  template: `
    <h2>Rappel de publication</h2>
    @if (setting(); as s) {
      <form (submit)="$event.preventDefault(); save(time.value, enabled.checked)">
        <label>Heure du rappel
          <input #time type="time" [value]="s.time.slice(0, 5)" required />
        </label>
        <label class="inline">
          <input #enabled type="checkbox" [checked]="s.enabled" /> Rappel actif
        </label>
        <button type="submit">Enregistrer</button>
      </form>
    }
    @if (saved()) {
      <p class="ok" role="status">Réglage enregistré.</p>
    }
    @if (error()) {
      <p class="error" role="alert">{{ error() }}</p>
    }
  `,
})
export class ReminderCard implements OnInit {
  private readonly api = inject(InsightApi);
  protected readonly setting = signal<ReminderSetting | null>(null);
  protected readonly saved = signal(false);
  protected readonly error = signal('');

  ngOnInit() {
    this.api.reminder().subscribe({
      next: (s) => this.setting.set(s),
      error: (e) => this.error.set(errorMessage(e)),
    });
  }

  protected save(time: string, enabled: boolean) {
    this.saved.set(false);
    this.error.set('');
    if (!time) {
      this.error.set('Choisissez une heure.');
      return;
    }
    this.api.saveReminder(time, enabled).subscribe({
      next: (s) => {
        this.setting.set(s);
        this.saved.set(true);
      },
      error: (e) => this.error.set(errorMessage(e)),
    });
  }
}
