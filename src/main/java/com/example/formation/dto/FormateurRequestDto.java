package com.example.formation.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class FormateurRequestDto {

    private String nom;
    private String prenom;
    private String num_tel;
    private String CIN;
    private String email;
    private String specialité;
    private String statut;



}
