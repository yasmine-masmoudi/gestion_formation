package com.example.formation.dto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class EnseignementInstanceDto {
    private Long formateurId;
    private Long instanceformationId;
    private Long matiereId;
    private String matiereNom; // Nom de la matière
    private int nbreHeures;
    private double prixHeures;

    // Informations sur le formateur
    private String formateurNom;
    private String formateurPrenom;

}
