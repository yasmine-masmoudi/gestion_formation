package com.example.formation.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class SeanceResponseDto {
    private Long id;
    private String title;
    private String dateSeance;
    private String start;
    private String end;
    private boolean realisee;
    private double somDepenses;
    private String statut;
    private String dateCreation;
    private String dateModification;
    private String dateArchivage;
    private Long formateurId;
    private Long instanceFormationId;
    private Long salleId;
    private List<Long> presenceEtudiantIds;
}
