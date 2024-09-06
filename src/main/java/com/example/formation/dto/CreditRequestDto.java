package com.example.formation.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreditRequestDto {
    private double montantComplet;
    private String type;
    private double avance;
    private Long enseignementId; // ID de l'enseignement associé
}
