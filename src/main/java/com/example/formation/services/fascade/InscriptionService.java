package com.example.formation.services.fascade;

import com.example.formation.dto.*;
import com.example.formation.models.InscriptionEntity;
import com.example.formation.models.InscriptionKey;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

public interface InscriptionService {

    InscriptionInstanceDto save(InscriptionRequestDto inscriptionRequestDto);

    InscriptionInstanceDto update(InscriptionRequestDto inscriptionRequestDto, Long instFormationId, Long etudiantId);

//    void archiverInscription(Long instFormationId, Long etudiantId);

    Page<InscriptionEtudiantDto> findAll(Pageable pageable);

    InscriptionEtudiantDto findById(Long instFormationId, Long etudiantId);

    void deleteInscription(Long instFormationId, Long etudiantId);

    void checkMontantComplet(Long instFormationId, Long etudiantId);

    List<TrancheResponseDto> getTranches(Long instFormationId, Long etudiantId);

//    List<InscriptionEtudiantDto> afficherListeInscriArchivees();  // Nouvelle méthode

    List<InscriptionEtudiantDto> findByEtudiant(Long etudiantId);


    Optional<InscriptionEntity> findById(InscriptionKey inscriptionId);

    List<InscriptionEtudiantDto> findByStatut(String statut);

    List<InscriptionEtudiantDto> findByDateRange(String startDate, String endDate);

    Page<InscriptionEtudiantDto> findByFilters(String statut, String startDate, String endDate, int page, int size);

}
