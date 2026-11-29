import { Injectable, signal } from '@angular/core';

export type Role = 'MERCHANT' | 'COOK';

/**
 * Identite de developpement, en attendant identity-service et l'API Gateway.
 * A remplacer par le JWT : la Gateway posera alors elle-meme les en-tetes X-User-*.
 */
@Injectable({ providedIn: 'root' })
export class Session {
  readonly userId = signal('11111111-1111-1111-1111-111111111111');
  readonly role = signal<Role>('MERCHANT');
}
