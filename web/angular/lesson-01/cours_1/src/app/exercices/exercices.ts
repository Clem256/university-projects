import {ChangeDetectionStrategy, Component, computed, inject, Input, OnInit, signal} from '@angular/core';
import '@angular/common/locales/global/fr'
import {DatePipe} from '@angular/common';
import {ExerciceService} from '../services/exercice-service';
import {ExercisesService} from '../services/exercises-service';
import {SearchComponent} from '../form/search-component/search-component';
import {Router, RouterLink} from '@angular/router';

@Component({
  selector: 'iut-exercices',
  templateUrl: './exercices.html',
  styleUrls: ['./exercices.css'],
  imports: [
    DatePipe,
    SearchComponent,
    RouterLink
  ],
  changeDetection: ChangeDetectionStrategy.OnPush
})
export class Exercices{
  private readonly router = inject(Router);
  private exercicesServices = inject(ExercisesService)
  tabExercices = this.exercicesServices.tabExercises;
  @Input() searchValue = signal<String>('');
  addExercice(){
    this.exercicesServices.create({title: 'enfer', dueDate: new Date(), submited: false});
    console.log(this.searchValue());
    this.router.navigateByUrl('addExercise');
  }

  deleteExercice(id: String | undefined){
    if(id !== undefined) {
      this.exercicesServices.delete(id);
    } else {
      console.log('ID NULL');
    }
  }
  filterValue(event: String | null){
    console.log('valeur recu:', event);
    if (event !== null) {
      this.searchValue.set(event);
    } else {
      console.log('VALEUR NULL');
    }
  }

  protected readonly selectedExercises = computed(() =>
    this.tabExercices().filter(exercice =>
      exercice.title.toLowerCase().includes(this.searchValue().toLowerCase())
    )
  );
}
