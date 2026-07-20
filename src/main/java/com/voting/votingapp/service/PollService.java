package com.voting.votingapp.service;

import com.voting.votingapp.model.Poll;
import com.voting.votingapp.repository.PollRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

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

    //Get all the polls inside the database
    public List<Poll> getAllPolls() {
        return pollRepository.findAll();
    }

    //Getting the value of the poll with help of a specific ID
    public Optional<Poll> getPollByID(Long id) {
        return pollRepository.findById(id);
    }
}
