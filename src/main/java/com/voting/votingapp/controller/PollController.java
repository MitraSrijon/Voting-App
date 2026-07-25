package com.voting.votingapp.controller;

import com.voting.votingapp.model.Poll;
import com.voting.votingapp.model.Vote;
import com.voting.votingapp.service.PollService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/polls")
@CrossOrigin(origins = "http://localhost:4200/")
public class PollController {

    //Creating objeect of service class
    private final PollService pollService;

    //constructor injection
    public PollController(PollService pollService){
        this.pollService = pollService;
    }

    //Creating Poll
    @PostMapping
    public Poll createPoll(@RequestBody Poll poll){
        return pollService.createPoll(poll);
    }

    //Getting all the polls present in our database
    @GetMapping
    public List<Poll> getAllPolls(){
        return pollService.getAllPolls();
    }

    //Getting the poll by id
    @GetMapping("/{id}")
    public ResponseEntity<Poll> getPollByID(@PathVariable Long id){
        return pollService.getPollByID(id)
                .map(ResponseEntity :: ok)
                .orElse(ResponseEntity.notFound().build());
    }

    //Logic of adding the vote
    @PostMapping("/vote")
    public void vote(@RequestBody Vote vote){
        pollService.vote(vote.getPollId() , vote.getOptionIndex());
    }

}
