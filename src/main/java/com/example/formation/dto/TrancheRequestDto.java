package com.example.formation.dto;

import com.example.formation.models.InscriptionKey;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TrancheRequestDto {

    @DecimalMin(value = "0.0", inclusive = true, message = "La valeur doit être positive")
    private double valeur;
    @NotBlank(message = "Le type ne peut pas être vide")
    private String type;
    private String date;
    private String statut;
    private String dateCreation;
    private String dateModification;
    private String dateArchivage;
    @NotNull(message = "L'identifiant de l'inscription ne peut pas être nul")
    private InscriptionKey inscriptionId;
}
