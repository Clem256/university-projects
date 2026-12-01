import {Pipe, PipeTransform} from '@angular/core';

@Pipe({
  name: 'reversePipe'
})
export class reversePipe implements PipeTransform {
  transform(value: string): string {
    return value.split('').reverse().join('');
  }
}
