import {ChangeDetectionStrategy, Component, inject, OnInit} from '@angular/core';
import {FormBuilder, ReactiveFormsModule, Validators} from '@angular/forms';
import {formatDate} from '@angular/common';
import {ExerciceModel} from '../../models/exercice-model';
import {ExercisesService} from '../../services/exercises-service';
import {Router} from '@angular/router';

@Component({
  selector: 'iut-add-exercice',
  imports: [
    ReactiveFormsModule
  ],
  templateUrl: './add-exercice.html',
  styleUrl: './add-exercice.css',
  changeDetection: ChangeDetectionStrategy.OnPush
})
export class AddExercice{
  private fb = inject(FormBuilder);
  private startDate = new Date(Date.now());
  private exerciseService = inject(ExercisesService);
  private router = inject(Router);

  protected titleFc = this.fb.control('', Validators.required);
  protected dueDateFc = this.fb.control(formatDate(this.startDate, 'yyyy-MM-dd', 'en'), Validators.required);
  protected submitedFc = this.fb.control(false, Validators.required);

  protected readonly exerciseGroup = this.fb.group({
    title : this.titleFc,
    dueDate : this.dueDateFc,
    submitted : this.submitedFc
  });

  addExercice() {
    this.exerciseService.create(
      {
        id : '',
        title : this.titleFc.value ?? '',
        dueDate : new Date(this.dueDateFc.value ?? ''),
        submited : this.submitedFc.value ?? false
      }
    )
    this.router.navigateByUrl('');
  }

}
