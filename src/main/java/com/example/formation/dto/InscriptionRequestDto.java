package com.example.formation.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class InscriptionRequestDto {

    @NotNull(message = "ID de la formation ne peut pas être null")
    private Long instFormationId;
    @NotNull(message = "ID de l'étudiant ne peut pas être null")
    private Long etudiantId;
    private boolean montantComplet;
    private double somTranches;
    private String dateCreation;
    private String dateModification;
//    private String dateArchivage;
}
