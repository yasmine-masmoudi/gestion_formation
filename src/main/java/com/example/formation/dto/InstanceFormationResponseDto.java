package com.example.formation.dto;

import lombok.Data;

import java.util.Date;
import java.util.List;
@Data
public class InstanceFormationResponseDto {
    private Long id;
    private double prix;
    private int nbreHeures;
    private double somDepenses;
    private String debut;
    private String fin;
    private String statut;
    private String dateCreation;
    private String dateModification;
    private String dateArchivage;
    private FormationResponseDTO formation;

}
