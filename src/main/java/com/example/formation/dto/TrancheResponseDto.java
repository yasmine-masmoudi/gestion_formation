package com.example.formation.dto;

import com.example.formation.models.InscriptionKey;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TrancheResponseDto {
    private Long id;
    private double valeur;
    private String type;
    private String date;
    private String statut;
    private String dateCreation;
    private String dateModification;
    private String dateArchivage;
    private InscriptionKey inscriptionId;
    private Long idEtudiant;
    private String nom;
    private String prenom;
}
