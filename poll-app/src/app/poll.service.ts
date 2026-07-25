import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Poll } from './poll.models';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root',
})
export class PollService {
  private baseUrl = 'http://localhost:8081/api/polls';

  constructor(private http: HttpClient) {}

  //Logic of createPoll
  createPoll(poll: Poll): Observable<Poll> {
    return this.http.post<Poll>(this.baseUrl, poll);
  }

  //Logig of getting the poll
  getPolls(): Observable<Poll[]> {
    return this.http.get<Poll[]>(this.baseUrl);
  }

  //Logic of voting
  vote(pollID: number, optionIndex: number): Observable<void> {
    const url = '${{this.baseUrl}/vote}';
    return this.http.post<void>(url, { pollID, optionIndex });
  }
}
