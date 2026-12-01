import {ChangeDetectionStrategy, Component, EventEmitter, OnInit, Output, output} from '@angular/core';
import {FormControl, ReactiveFormsModule} from '@angular/forms';
import {debounceTime, distinctUntilChanged, skipUntil, timeInterval} from 'rxjs';

@Component({
  selector: 'iut-search-component',
  imports: [
    ReactiveFormsModule
  ],
  templateUrl: './search-component.html',
  styleUrl: './search-component.css',
  changeDetection: ChangeDetectionStrategy.OnPush
})
export class SearchComponent implements OnInit{
  searchControl = new FormControl<String|null>(null);
  @Output() search = new EventEmitter<String | null>();

  ngOnInit() {
    this.searchControl.valueChanges
      .pipe(
        debounceTime(500),
        distinctUntilChanged()
      )
      .subscribe(value => {
        console.log('valeur modifiée:', value);
        this.search.emit(this.searchControl.value);
      });
  }
}
