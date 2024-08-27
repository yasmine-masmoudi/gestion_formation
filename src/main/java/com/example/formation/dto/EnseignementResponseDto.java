package com.example.formation.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class EnseignementResponseDto {
    private Long instanceFormationId; // ID de l'InstanceFormation
    private Long formateurId;         // ID du Formateur
    private Long matiereId;           // ID de la Matière
    private int nbreHeures;           // Nombre d'heures
    private double prixHeures;        // Prix par heure
    private String instanceFormationNom; // Optionnel : Nom de l'InstanceFormation
    private String formateurNom;     // Optionnel : Nom du Formateur
    private String matiereNom;       // Optionnel : Nom de la Matière
    private String date_creation;
    private String date_modification;
    private String date_archivage;

}
