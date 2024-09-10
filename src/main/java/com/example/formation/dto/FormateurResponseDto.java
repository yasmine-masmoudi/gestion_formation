package com.example.formation.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class FormateurResponseDto {
    private Long id;
    private String nom;
    private String prenom;
    private String num_tel;
    private String email;
    private String CIN;
    private String specialité;
    private String statut;
    private String date_creation;
    private String date_modification;
    private String date_archivage;
}
