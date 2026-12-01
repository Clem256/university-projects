import {HttpErrorResponse, HttpEvent, HttpHandlerFn, HttpInterceptorFn, HttpRequest} from '@angular/common/http';
import {Observable, tap} from 'rxjs';
import {inject} from '@angular/core';
import {MessagesService} from '../services/messages-service';

export const httpErrorInterceptor: HttpInterceptorFn =
  (req, next) => {
    const messagesService = inject(MessagesService);
    return next(req).pipe(
      tap({
        next : (event) => {
          if (req.method == "POST"){
            messagesService.add({content: 'Exercice créé avec succès', category: 'validation'});
          }
        },
        error: (error: HttpErrorResponse) => {
          messagesService.add({content: 'Problème réseau ou côté serveur', category: "warning"});
          throw error;
        }
      })
    )
};
