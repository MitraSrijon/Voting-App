import { Component, OnInit } from '@angular/core';
import { PollService } from '../poll.service';
import { Poll } from '../poll.models';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-poll',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './poll.html',
  styleUrl: './poll.css',
})
export class PollComponent implements OnInit {
  newPoll: Poll = {
    id: 0,
    question: '',
    options: [
      { voteOption: '', voteCount: 0 },
      { voteOption: '', voteCount: 0 },
      { voteOption: '', voteCount: 0 },
      { voteOption: '', voteCount: 0 },
    ],
  };

  polls: Poll[] = [];
  constructor(private pollservice: PollService) {}

  ngOnInit(): void {
    this.loadPolls();
  }

  loadPolls() {
    this.pollservice.getPolls().subscribe({
      next: (data) => {
        console.log('Received data:', data);
        this.polls = data;
      },
      error: (error) => {
        console.error('Error fetching polls : ', error);
      },
    });
  }

  resetPoll() {
    this.newPoll = {
      id: 0,
      question: '',
      options: [
        { voteOption: '', voteCount: 0 },
        { voteOption: '', voteCount: 0 },
        { voteOption: '', voteCount: 0 },
        { voteOption: '', voteCount: 0 },
      ],
    };
  }

  addOption() {
    this.newPoll.options.push({ voteOption: '', voteCount: 0 });
  }

  createPoll() {
    this.pollservice.createPoll(this.newPoll).subscribe({
      next: (createPoll) => {
        this.polls.push(createPoll);
        this.resetPoll();
      },
      error: (error) => {
        console.error('Error creating polls : ', error);
      },
    });
  }

  vote(pollID: number, optionIndex: number) {
    this.pollservice.vote(pollID, optionIndex).subscribe({
      next: () => {
        const poll = this.polls.find((p) => p.id === pollID);
        if (poll) {
          poll.options[optionIndex].voteCount++;
        }
      },
      error: (error) => {
        console.error('Error voting on a poll:', error);
      },
    });
  }

  trackByIndex(index: number): number {
    return index;
  }
}
