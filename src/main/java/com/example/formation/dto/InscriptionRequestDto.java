package com.example.formation.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class InscriptionRequestDto {
    private Long instFormationId;
    private Long etudiantId;
    private boolean montantComplet;
    private double somTranches;
    private String dateCreation;
    private String dateModification;
    private String dateArchivage;
}
