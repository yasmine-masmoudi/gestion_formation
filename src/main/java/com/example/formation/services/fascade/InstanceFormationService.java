package com.example.formation.services.fascade;

import com.example.formation.dto.FormationRequestDto;
import com.example.formation.dto.FormationResponseDTO;
import com.example.formation.dto.InstanceFormationRequestDto;
import com.example.formation.dto.InstanceFormationResponseDto;
import com.example.formation.models.InstanceFormationEntity;


import java.util.Date;
import java.util.List;
import java.util.Optional;

public interface InstanceFormationService {

    InstanceFormationResponseDto saveInstanceFormation(InstanceFormationRequestDto Instanceformation);
    InstanceFormationResponseDto findById(Long ID);
    List<InstanceFormationResponseDto>findBydate_archivage(String date);
    List<InstanceFormationResponseDto> getAllInstanceFormations();
    List<InstanceFormationResponseDto> findbyprix(int i ,int prix);
    List<InstanceFormationResponseDto> findbydatedebut(String debut);
    List<InstanceFormationResponseDto> findbysession(int session);
    List<InstanceFormationResponseDto> findbyfin(String fin);
    List<InstanceFormationResponseDto> findbystatut( String statut);
    InstanceFormationResponseDto updateInstanceFormation(InstanceFormationRequestDto Instanceformation,  Long ID);


}
