package com.example.formation.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreditResponseDto {
    private Long id;
    private double montantComplet;
    private String type;
    private String statut;
    private double avance;
    private Boolean estPaye = false;  // Indicateur de paiement complet
    private String dateCreation;      // Date gérée côté back-end
    private String dateModification;  // Date gérée côté back-end
    private String dateArchivage;     // Date gérée côté back-end
    private EnseignementResponseDto enseignement; // Détails de l'enseignement associé
}
