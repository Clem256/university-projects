import { ComponentFixture, TestBed } from '@angular/core/testing';

import { AddExercice } from './add-exercice';

describe('AddExercice', () => {
  let component: AddExercice;
  let fixture: ComponentFixture<AddExercice>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [AddExercice]
    })
    .compileComponents();

    fixture = TestBed.createComponent(AddExercice);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
