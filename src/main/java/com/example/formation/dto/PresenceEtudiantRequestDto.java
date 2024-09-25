package com.example.formation.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PresenceEtudiantRequestDto {

    @NotNull(message = "L'ID de l'étudiant est obligatoire")
    private Long etudiantId;

    @NotNull(message = "L'ID de la séance est obligatoire")
    private Long seanceId;

    @NotNull(message = "Le statut de présence est obligatoire")
    private boolean presence;
}
