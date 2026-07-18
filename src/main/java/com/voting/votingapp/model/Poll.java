package com.voting.votingapp.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
public class Poll {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long ID;
    private String question;

    @ElementCollection //This annotation helps to create a separate table. It maps it using @ID which we specified.
    private List<String> options = new ArrayList<>();

    @ElementCollection
    private List<String> votes = new ArrayList<>();
}
