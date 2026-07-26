package com.voting.votingapp.service;

import com.voting.votingapp.model.OptionVote;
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

    //Logic of adding votes
    public void vote(Long pollId, Long optionIndex) {

        //Get the poll from database using the ID , incase thhe index is wrong or the given
        //index does not exist , show error
        Poll poll = pollRepository.findById(pollId)
                .orElseThrow(() -> new RuntimeException("Poll Not Found!"));

        //Get all the options from that poll
        List<OptionVote> options = poll.getOptions();

        //If the index given by the user is wrong
        if(optionIndex < 0 || optionIndex >= options.size()){
            throw new IllegalArgumentException("Invalid option index");
        }

        //Select the particular option using the optionIndex
        OptionVote selectedOption = options.get(Math.toIntExact(optionIndex));

        //Increment the vote of that option
        selectedOption.setVoteCount(selectedOption.getVoteCount() + 1);

        //Saving the database
        pollRepository.save(poll);

    }
}
