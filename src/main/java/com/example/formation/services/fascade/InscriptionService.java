package com.example.formation.services.fascade;

import com.example.formation.dto.InscriptionRequestDto;
import com.example.formation.dto.InscriptionEtudiantDto;
import com.example.formation.dto.InscriptionInstanceDto;
import com.example.formation.dto.TrancheResponseDto;

import java.util.List;

public interface InscriptionService {

    InscriptionInstanceDto save(InscriptionRequestDto inscriptionRequestDto);

    InscriptionInstanceDto update(InscriptionRequestDto inscriptionRequestDto, Long instFormationId, Long etudiantId);

    void archiverInscription(Long instFormationId, Long etudiantId, String dateArchivage);

    List<InscriptionEtudiantDto> findAll();

    InscriptionEtudiantDto findById(Long instFormationId, Long etudiantId);

    void deleteInscription(Long instFormationId, Long etudiantId);

    void checkMontantComplet(Long instFormationId, Long etudiantId);

    List<TrancheResponseDto> getTranches(Long instFormationId, Long etudiantId);

    List<InscriptionEtudiantDto> afficherListeInscriArchivees();  // Nouvelle méthode
}
