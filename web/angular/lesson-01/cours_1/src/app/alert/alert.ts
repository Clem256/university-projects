import {ChangeDetectionStrategy, Component, inject, input, OnDestroy, OnInit} from '@angular/core';
import {MessageModel} from '../models/message-model';
import {reversePipe} from '../nom-pipe';
import {MessagesService} from '../services/messages-service';
import {async, interval, Subscription} from 'rxjs';
@Component({
  selector: 'iut-alert',
  templateUrl: './alert.html',
  styleUrls: ['./alert.css'],
  imports: [
    reversePipe
  ],
  changeDetection: ChangeDetectionStrategy.OnPush
})
export class Alert implements OnInit, OnDestroy{
  readonly alert = input.required<MessageModel[]>();
  private messagesService = inject(MessagesService); // très important car sinon casse tout

  private subscription!: Subscription;
  ngOnInit(): void {
    this.subscription = interval(1000)
      .subscribe();
  }
  ngOnDestroy(): void {
    this.subscription.unsubscribe();
  }

  public removeAlert(item : MessageModel){
    const index = this.alert().indexOf(item);
    this.messagesService.delete(index);
  }

}

