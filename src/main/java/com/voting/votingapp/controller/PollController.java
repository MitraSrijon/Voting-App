package com.voting.votingapp.controller;

import com.voting.votingapp.model.Poll;
import com.voting.votingapp.service.PollService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/polls")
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

}
