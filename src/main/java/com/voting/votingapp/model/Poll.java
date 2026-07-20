package com.voting.votingapp.model;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@JsonPropertyOrder({"ID" , "question" , "options"})
@Entity
@Data
@NoArgsConstructor
public class Poll {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long ID;
    private String question;

    @ElementCollection //This annotation helps to create a separate table. It maps it using @ID which we specified.
    private List<OptionVote> options = new ArrayList<>();

}
