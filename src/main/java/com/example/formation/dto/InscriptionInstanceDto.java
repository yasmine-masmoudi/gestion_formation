package com.example.formation.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class InscriptionInstanceDto {

    private Long instFormationId;
    private Long etudiantId;
    private boolean montantComplet;
    private double somTranches;
    private String nomEtudiant;
    private String prenomEtudiant;
}
