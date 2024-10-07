package com.example.formation.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EtudiantRequestDto {

    private Long id;

    @NotBlank(message = "Le nom est requis et ne doit pas être vide.")
    private String nom;

    @NotBlank(message = "Le prénom est requis et ne doit pas être vide.")
    private String prenom;

    @NotBlank(message = "Le numéro de téléphone est requis et ne doit pas être vide.")
    private String numTel;

    @Email(message = "Le format de l'email est invalide.")
    @NotBlank(message = "L'email est requis et ne doit pas être vide.")
    private String email;

    private String statut;
    private String date_creation;
    private String date_modification;
    private String date_archivage;

//    // Liste de clés composites pour les inscriptions
//    private List<InscriptionKeyDto> inscriptionsKeys;
//
//    // Liste de clés composites pour les présences
//    private List<PresenceEtudiantKeyDto> presencesEtudiantsKeys;
}
