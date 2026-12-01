import { Routes } from '@angular/router';
import {Exercices} from './exercices/exercices';
import {AddExercice} from './exercices/add-exercice/add-exercice';

export const routes: Routes = [
  {
    path: '',
    component: Exercices,
    title: 'Exercices - acceuil',
  },
  {
    path : 'addExercise',
    component: AddExercice,
    title: "Ajouter un exercice",
  }
];
