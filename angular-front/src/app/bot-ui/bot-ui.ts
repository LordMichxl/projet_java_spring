import {Component, inject} from '@angular/core';
import {FormsModule} from '@angular/forms';
import {map, Observable} from 'rxjs';
import {HttpClient, HttpDownloadProgressEvent, HttpEventType} from '@angular/common/http';
import {AsyncPipe} from '@angular/common';
import {MarkdownComponent} from 'ngx-markdown';
import {LoadingService} from '../services/loading';

@Component({
  selector: 'app-bot-ui',
  imports: [
    FormsModule,
    AsyncPipe,
    MarkdownComponent
  ],
  templateUrl: './bot-ui.html',
  styleUrl: './bot-ui.css',
})
export class BotUi {
  query : any;
  http = inject(HttpClient);
  response$! : Observable<any>
  public loadService = inject(LoadingService);
  protected askAgent() {
    this.response$ = this.http
      .get("http://localhost:9999/EBANK-BOT/chat", {
        params: {query: this.query ?? ''},
        responseType: 'text'
      });

  }
  askAgentStream() {
    this.response$ = this.http
      .get("http://localhost:9999/EBANK-BOT/chatStream",
        {params: {query: this.query ?? ''}, responseType: 'text', observe: "events", reportProgress: true})
      .pipe(map(event => {
        switch (event.type) {
          case HttpEventType.Sent:
            return {'type': 'Sent'}
          case HttpEventType.DownloadProgress:
            return {type: "Response", content: this.parseStreamResponse((event as HttpDownloadProgressEvent).partialText)}
          case HttpEventType.Response:
            return {type: "Response", content: this.parseStreamResponse(event.body)}
          default :
            return {type: 'Other', data: event}
        }
      }))
  }

  private parseStreamResponse(content: string | null | undefined): string {
    return (content ?? '')
      .replace(/(^|\r?\n)data: ?/g, '$1')
      .replace(/\r?\n\r?\n/g, '');
  }

}
