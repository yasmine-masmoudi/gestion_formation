package com.example.formation.dto;
import com.example.formation.models.MatiereEntity;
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
        private String date_creation;
        private String date_modification;
        private Date date_archivage;
//        private List<InstanceFormationResponseDto> instancesFormation;
        private List<MatiereResponseDto> matiere;


}


