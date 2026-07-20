package com.voting.votingapp.service;

import com.voting.votingapp.model.Poll;
import com.voting.votingapp.repository.PollRepository;
import org.springframework.stereotype.Service;

@Service
public class PollService {

    //Creating the object of PollRepo
    private final PollRepository pollRepository;

    //Constructor injection
    public PollService(PollRepository pollRepository){
        this.pollRepository = pollRepository;
    }

    //Creating a poll
    public Poll createPoll(Poll poll) {
        return pollRepository.save(poll);
    }
}
