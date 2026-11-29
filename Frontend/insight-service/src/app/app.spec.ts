import { provideHttpClient } from '@angular/common/http';
import { provideHttpClientTesting } from '@angular/common/http/testing';
import { TestBed } from '@angular/core/testing';
import { App } from './app';
import { Session } from './core/session';

describe('App', () => {
  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [App],
      providers: [provideHttpClient(), provideHttpClientTesting()],
    }).compileComponents();
  });

  it('shows the four insight screens and the sales list to a merchant', async () => {
    const fixture = TestBed.createComponent(App);
    await fixture.whenStable();
    const titles = [...fixture.nativeElement.querySelectorAll('h2')].map((h) => h.textContent);
    expect(titles).toEqual([
      'Prévision des invendus',
      'Prix suggéré',
      "Bilan d'impact",
      'Rappel de publication',
      'Historique des ventes',
    ]);
  });

  it('hides forecast and reminder from a cook', async () => {
    TestBed.inject(Session).role.set('COOK');
    const fixture = TestBed.createComponent(App);
    await fixture.whenStable();
    const titles = [...fixture.nativeElement.querySelectorAll('h2')].map((h) => h.textContent);
    expect(titles).toEqual(['Prix suggéré', "Bilan d'impact", 'Historique des ventes']);
  });
});
