package com.example.formation.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class EnseignementFormateurDto {
    private Long formateurId;
    private Long instanceformationId;
    private Long matiereId;
    private Long formatinonId;
    private String matiereNom; // Nom de la matière
    private int nbreHeures;
    private double prixHeures;
    private String nomFormation;
    private String debutInstance;
    private String finInstance;

}
