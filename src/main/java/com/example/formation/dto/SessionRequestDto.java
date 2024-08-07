package com.example.formation.dto;

import lombok.Data;

@Data
public class SessionRequestDto {
    private String debut;
    private String fin;
    private int nbreTotalFormation;
    private double prixTotalFormation;
    private double somDepenses;
    private String statut;
    private String dateCreation;
    private String dateModification;
    private String dateArchivage;
}
