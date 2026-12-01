import { Component, inject, signal } from '@angular/core';
import {RouterLink, RouterOutlet} from '@angular/router';
import { Alert } from './alert/alert';
import { Exercices } from './exercices/exercices';
import { MessageModel } from './models/message-model';
import { MessagesService } from './services/messages-service';

@Component({
  selector: 'iut-root',
  imports: [RouterOutlet, Alert],
  templateUrl: './app.html',
  styleUrl: './app.css',
})
export class App {
  private messagesService = inject(MessagesService); // très important car sinon casse tout
  tabMessages = this.messagesService.getAll();

  protected readonly title = signal('cours_1');
  constructor() {
    setTimeout(() => {
      this.title.set('titre 2');
    }, 1000);
  }
  protected readonly food = signal(['Pizza', 'Pasta', 'Parmesan']);
  protected readonly alert: MessageModel = {
    content: 'ceci est une alerte de ouf',
    category: 'info',
  };

}
