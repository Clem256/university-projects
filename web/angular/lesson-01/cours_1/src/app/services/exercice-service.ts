import {Injectable, signal} from '@angular/core';
import {ExerciceModel} from '../models/exercice-model';

@Injectable({
  providedIn: 'root'
})
export class ExerciceService {
  protected readonly exercices = signal<ExerciceModel[]>([
    { id: "1", title: "Exercice 1", dueDate: new Date("2025-06-30"), submited: false },
  ]);
readonly tabExercices = this.exercices.asReadonly();

  fillWithExamples() {
    this.add({ id: "2", title: "Exercice 2", dueDate: new Date("2025-07-15"), submited: true },);
    this.add({ id: "3", title: "Exercice 3", dueDate: new Date("2025-08-01"), submited: false });
  }

  getAll() {
    if (this.tabExercices().length === 1) {
      this.fillWithExamples();
    }
    return this.tabExercices;
  }
  delete(index: number) {
    const updated = this.exercices().filter((_, i) => i !== index);
    this.exercices.set(updated);
  }

  add(exercice : ExerciceModel) {
    this.exercices.set([...this.exercices(), exercice])
  }

}
