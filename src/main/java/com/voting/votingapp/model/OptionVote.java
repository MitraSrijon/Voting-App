package com.voting.votingapp.model;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import jakarta.persistence.Embeddable;
import lombok.Data;
import lombok.NoArgsConstructor;

@JsonPropertyOrder({"voteOption" , "voteCount"})
@Data
@NoArgsConstructor
@Embeddable
public class OptionVote {

    private String voteOption;
    private Long voteCount = 0L;

}
