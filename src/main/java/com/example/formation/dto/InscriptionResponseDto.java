package com.example.formation.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class InscriptionResponseDto {

    private Long instFormationId;
    private Long etudiantId;
    private boolean montantComplet;
    private double somTranches;
    private String nomFormation;
    private String nomEtudiant;
    private String prenomEtudiant;
}
