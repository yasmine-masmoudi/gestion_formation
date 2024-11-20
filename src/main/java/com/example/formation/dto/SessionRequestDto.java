package com.example.formation.dto;

import com.example.formation.dto.InstanceFormationRequestDto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.util.List;

@Data
public class SessionRequestDto {

    @NotBlank(message = "Le statut ne peut pas être vide")
    @Size(max = 255, message = "Le statut ne peut pas dépasser 255 caractères")
    private String statut;

    @NotNull(message = "La date de début ne peut pas être nulle")
    private String debut;

    @NotNull(message = "La date de fin ne peut pas être nulle")
    private String fin;

    @Positive(message = "Le nombre total de formations doit être positif")
    private int nbreTotalFormation;

    // Ajout du champ nbreTotalHeures
    @Positive(message = "Le nombre total d'heures doit être positif")
    private int nbreTotalHeures;

    @Positive(message = "Le prix total de la formation doit être positif")
    private double prixTotalFormation;

    @Positive(message = "Le montant des dépenses doit être positif")
    private double somDepenses;

    private String dateCreation;
    private String dateModification;
    private String dateArchivage;

    // Ajout de la liste des instances de formation
    private List<InstanceFormationRequestDto> instancesFormation;
}
