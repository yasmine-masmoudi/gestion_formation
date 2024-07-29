package com.example.formation.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PresenceEtudiantRequestDto {
    private Long seanceId;   // ID de la séance
    private Long etudiantId; // ID de l'étudiant
    private boolean presence;
}
