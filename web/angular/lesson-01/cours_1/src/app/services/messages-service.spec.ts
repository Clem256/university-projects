import { TestBed } from '@angular/core/testing';

import { MessagesService } from './messages-service';
import { MessageModel } from '../models/message-model';

describe('MessagesService', () => {
  let service: MessagesService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(MessagesService);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });

  it('should fill with 3 messages', () => {
    service.fillWithExamples();
    expect(service.tabMessages().length).withContext('fillWithExemples should fill array with the 3 provided examples').toEqual(3);
  });

  it('should delete a message', () => {
    service.fillWithExamples();
    service.delete(2);
    expect(service.tabMessages().length).withContext('delete should filter messages with ids different from the parameter').toEqual(2);
  });

  const test1: MessageModel = { content: 'test', category: 'info' };
  const test2: MessageModel = { content: 'test2', category: 'warning' };


  it('should add a message', () => {
    service.fillWithExamples();
    service.add(test1);
    expect(service.tabMessages().length)
      .withContext('add() should add a message')
      .toEqual(4);
    expect(service.tabMessages()[3].category)
      .withContext('add() should add a message with the correct category')
      .toEqual('info');
    service.delete(2);
    service.add(test2);
    expect(service.tabMessages().length)
      .withContext('add() should increment the message count')
      .toEqual(4);
  });

});
