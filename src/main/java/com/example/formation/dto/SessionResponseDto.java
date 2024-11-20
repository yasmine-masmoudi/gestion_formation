package com.example.formation.dto;

import lombok.Data;

import java.util.List;

@Data
public class SessionResponseDto {
    private Long id;
    private String debut;
    private String fin;
//    private String nbreTotalFormation;
    private int nbreTotalHeures;
    private double prixTotalFormation;
    private String somDepenses;
    private String statut;
    private String dateCreation;
    private String dateModification;
    private String dateArchivage;
    private EnseignementInstanceDto enseignementInstanceDto;
    private List<InstanceFormationResponseDto> instancesFormation;
    
}
