package com.example.formation.dto;

import com.example.formation.models.InscriptionKey;
import com.example.formation.models.PresenceEtudiantKey;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EtudiantRequestDto {

    private Long id;
    private String nom;
    private String prenom;
    private String num_tel;
    private String email;
    private String statut;
    private String date_creation;
    private String date_modification;
    private String date_archivage;

    // Liste de clés composites pour les inscriptions
    private List<InscriptionKeyDto> inscriptionsKeys;

    // Liste de clés composites pour les présences
    private List<PresenceEtudiantKeyDto> presencesEtudiantsKeys;
}
