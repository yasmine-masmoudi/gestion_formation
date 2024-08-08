package com.example.formation.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PresenceEtudiantResponseDto {
    private Long seanceId;
    private Long etudiantId;
    private boolean presence;
    private String etudiantNom;
    private String etudiantPrenom;
    private String seanceDebut;
    private String seanceFin;
}
