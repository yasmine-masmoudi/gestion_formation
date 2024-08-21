package com.example.formation.dto;

import lombok.Data;

@Data
public class SessionResponseDto {
    private Long id;
    private double debut;
    private String fin;
    private String nbreTotalFormation;
    private double prixTotalFormation;
    private String somDepenses;
    private String statut;
    private String dateCreation;
    private String dateModification;
    private String dateArchivage;
}
