package com.example.formation.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class InscriptionEtudiantDto {
    private Long instFormationId;
    private Long etudiantId;
    private boolean montantComplet;
    private double somTranches;
    private String nomFormation;
    private Long prixFormation;
    private String debutFormation;
    private String finFormation;
    private List<PresenceParEtudiantDto> presences;

}
