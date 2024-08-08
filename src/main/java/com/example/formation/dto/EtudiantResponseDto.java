package com.example.formation.dto;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EtudiantResponseDto {
    private Long id;
    private String nom;
    private String prenom;
    private String num_tel;
    private String email;
    private String statut;
    private String date_creation;
    private String date_modification;
    private String date_archivage;
    @JsonManagedReference
    private List<PresenceEtudiantResponseDto> presencesEtudiants;
    @JsonManagedReference
    private List<InscriptionEtudiantDto> inscriptions;
}
