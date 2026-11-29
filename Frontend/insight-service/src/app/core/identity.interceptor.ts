import { HttpInterceptorFn } from '@angular/common/http';
import { inject, isDevMode } from '@angular/core';
import { Session } from './session';

/** En developpement seulement : simule les en-tetes ajoutes par la Gateway. */
export const identityInterceptor: HttpInterceptorFn = (request, next) => {
  if (!isDevMode()) {
    return next(request);
  }
  const session = inject(Session);
  return next(
    request.clone({
      setHeaders: { 'X-User-Id': session.userId(), 'X-User-Role': session.role() },
    }),
  );
};
