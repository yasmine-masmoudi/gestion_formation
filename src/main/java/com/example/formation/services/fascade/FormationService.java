package com.example.formation.services.fascade;

import com.example.formation.dto.FormationRequestDto;
import com.example.formation.dto.FormationResponseDTO;
import com.example.formation.models.FormationEntity;
import jakarta.transaction.Transactional;

import java.util.List;


public interface FormationService {
    FormationResponseDTO saveFormation(FormationRequestDto formation);

    FormationResponseDTO findById(Long ID);

    List<FormationResponseDTO> findBydate_archivage(String date);


    List<FormationResponseDTO> getAllFormations();
    List<FormationResponseDTO> findbytitre(String titre);





    FormationResponseDTO updateFormation(FormationRequestDto formation, Long ID);

    void deleteFormation(long id);

    List<FormationResponseDTO> findbyniveau(String niveau);

    }


