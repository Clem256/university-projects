import {inject, Injectable, signal} from '@angular/core';
import {HttpClient, HttpErrorResponse} from '@angular/common/http';
import {ExerciceModel} from '../models/exercice-model';
import {catchError, of, tap} from 'rxjs';
import {MessagesService} from './messages-service';
import {httpErrorInterceptor} from '../interceptor/http-error-interceptor';

@Injectable({
  providedIn: 'root'
})
export class ExercisesService {
  private readonly http = inject(HttpClient);
  private apiURL = "https://68f9e9edef8b2e621e7e00e7.mockapi.io/";
  private readonly messagesService = inject(MessagesService);
  private readonly exercises = signal<ExerciceModel[]>([]);
  readonly tabExercises = this.exercises.asReadonly();

  constructor() {
    this.init();
  }

  private init() : void {
    this.http.get<ExerciceModel[]>(`${this.apiURL}exercises`)
      .pipe(
        catchError( err => {
          if (err.status == 403){
            this.messagesService.add({content: 'Erreur 404 : Contenu non trouvé.', category: 'warning'});
          }
          return of ([]);
        })
      )
      .subscribe( t => {
        this.exercises.set(t);
      })
  }

  create(exerciceModel: ExerciceModel) {
    this.http.post<ExerciceModel>(`${this.apiURL}exercises`, exerciceModel)
      .pipe(
        tap((newExercise) => {
          this.exercises.update((list) => [...list, newExercise]);
        }),
        catchError((error: HttpErrorResponse) => {
          this.messagesService.add({ content: 'Error creating exercise', category: 'error' });
          return of(null);
        })
      )
      .subscribe();
  }

  delete(id: String) {
    this.http.delete(`${this.apiURL}exercises/${id}`)
      .pipe(
        tap({
          next : (event) => {
            this.exercises.update(liste => liste.filter(e => e.id !== id));
          },
          error: (error: HttpErrorResponse) => {
            if(error.status == 404){
              this.messagesService.add({content: 'Erreur 404 pour la suppression', category: "warning"})
            }

          }
        })
      )
      .subscribe();
  }



}
