package com.example.formation.services.fascade;

import com.example.formation.dto.InscriptionRequestDto;
import com.example.formation.dto.InscriptionResponseDto;

import java.util.List;

public interface InscriptionService {

    InscriptionResponseDto save(InscriptionRequestDto inscriptionRequestDto);
    InscriptionResponseDto update(InscriptionRequestDto inscriptionRequestDto, Long instFormationId, Long etudiantId);
    void archiverInscription(Long instFormationId, Long etudiantId);
    List<InscriptionResponseDto> findAll();
    InscriptionResponseDto findById(Long instFormationId, Long etudiantId);
    void deleteInscription(Long instFormationId, Long etudiantId);


}
