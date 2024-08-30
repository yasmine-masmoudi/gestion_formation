package com.example.formation.services.fascade;

import com.example.formation.dto.FormationRequestDto;
import com.example.formation.dto.FormationResponseDTO;

import java.util.Date;
import java.util.List;


public interface FormationService {
    FormationResponseDTO saveFormation(FormationRequestDto formation);

    FormationResponseDTO findById(Long ID);

    //List<FormationResponseDTO> findBydate_archivage(Date date);




    List<FormationResponseDTO> getAllFormations();
    List<FormationResponseDTO> findbytitre(String titre);
    public FormationResponseDTO archiverFormation (Long id);




    FormationResponseDTO updateFormation(FormationRequestDto formation, Long ID);


    List<FormationResponseDTO> findbyniveau(String niveau);

    }


