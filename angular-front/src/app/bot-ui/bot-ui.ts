import {Component, inject} from '@angular/core';
import {FormsModule} from '@angular/forms';
import {Observable} from 'rxjs';
import {HttpClient} from '@angular/common/http';
import {AsyncPipe} from '@angular/common';
import {MarkdownComponent} from 'ngx-markdown';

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
  protected askAgent() {
    this.response$ = this.http
      .get("http://localhost:9999/EBANK-BOT/chat?query="+this.query,
        {responseType: 'text'})

  }
}
