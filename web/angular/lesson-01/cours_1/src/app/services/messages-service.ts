import {Injectable, signal} from '@angular/core';
import {MessageModel} from '../models/message-model';

@Injectable({
  providedIn: 'root'
})
export class MessagesService {
  private message = signal<MessageModel[]>([
    {content: "Coucou l'application", category: 'info'},

]);

  readonly tabMessages = this.message.asReadonly();

  fillWithExamples() {
    this.add({content: 'Alerte de ouf gedin', category: 'warning'});
    this.add( {content: 'Alerte de encore plus ouf gedin 2', category: 'validation'});
  }

  getAll() {
    if (this.tabMessages().length === 1) {
      this.fillWithExamples();
    }
    return this.tabMessages;
  }
  delete(index: number) {
    const updated = this.message().filter((_, i) => i !== index);
    this.message.set(updated);
  }


  add(message : MessageModel) {
    this.message.set([...this.message(), message])
  }
}
