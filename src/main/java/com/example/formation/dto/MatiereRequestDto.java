package com.example.formation.dto;

import lombok.Data;

import java.util.List;

@Data
public class MatiereRequestDto {    private String nom;
    private List<Long> enseignementIds; // Assuming you pass a list of IDs for the enseignements
    private List<Long> formationIds;
}
