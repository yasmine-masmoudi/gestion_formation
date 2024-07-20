package com.example.formation.dto;

import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EtudiantRequestDto {

    private String nom;
    private  String prenom;
    private String num_tel;
    private  String email;

}
