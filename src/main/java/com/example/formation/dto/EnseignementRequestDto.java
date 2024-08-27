package com.example.formation.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class EnseignementRequestDto {
    private Long instanceFormationId;
    private Long formateurId;
    private Long matiereId;
    private int nbreHeures;
    private double prixHeures;
}
