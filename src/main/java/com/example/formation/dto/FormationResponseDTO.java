package com.example.formation.dto;
import lombok.Data;

import java.util.Date;
import java.util.List;
@Data




    public class FormationResponseDTO {
        private Long id;
        private String titre;
        private String niveau;
        private String description;
        private String statut;
        private Date date_creation;
        private Date date_modification;
        private Date date_archivage;
        private List<Long> matieres; // IDs of MatiereEntity
        private List<Long> instancesFormation; // IDs of InstanceFormationEntity

    }


