package com.example.formation.dto;

import lombok.Data;

import java.util.Date;
import java.util.List;
@Data
public class FormationRequestDto {




        private String titre;
        private String niveau;
        private String description;
        private String statut;
        private String date_creation;
        private String date_modification;
        private Date date_archivage;
        private List<InstanceFormationRequestDto> instancesFormation;
        private List<MatiereRequestDto> matiere;



}

