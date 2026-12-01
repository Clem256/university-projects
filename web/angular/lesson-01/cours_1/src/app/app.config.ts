import { ApplicationConfig, provideZonelessChangeDetection, LOCALE_ID } from '@angular/core';
import { provideRouter } from '@angular/router';
import { routes } from './app.routes';
import {provideHttpClient, withFetch, withInterceptors} from '@angular/common/http';
import {httpErrorInterceptor} from './interceptor/http-error-interceptor';

export const appConfig: ApplicationConfig = {
  providers: [provideZonelessChangeDetection(), provideRouter(routes),
    {provide: LOCALE_ID, useValue: 'fr-FR'},provideHttpClient(withFetch()),
    provideHttpClient(withInterceptors([httpErrorInterceptor]), withFetch())
  ]
};
