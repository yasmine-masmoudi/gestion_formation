package com.example.formation.dto;

import com.example.formation.dto.InscriptionKeyDto;
import com.example.formation.dto.PresenceEtudiantKeyDto;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EtudiantRequestDto {

    private Long id;

    @NotBlank(message = "Nom is mandatory")
    private String nom;

    @NotBlank(message = "Prenom is mandatory")
    private String prenom;
<<<<<<< Updated upstream
    private String num_tel;
=======

    @Pattern(regexp = "\\d{8}", message = "NumTel must be a 8-digit number")
    private String numTel;

    @Email(message = "Email should be valid")
>>>>>>> Stashed changes
    private String email;

    private String statut;

    private String date_creation;

    private String date_modification;

    private String date_archivage;

    private List<InscriptionKeyDto> inscriptionsKeys;
    private List<PresenceEtudiantKeyDto> presencesEtudiantsKeys;
}
