package com.example.formation.services.fascade;

import com.example.formation.dto.EtudiantRequestDto;
import com.example.formation.dto.EtudiantResponseDto;
import com.example.formation.dto.InscriptionEtudiantDto;
import com.example.formation.dto.PresenceParEtudiantDto;
import com.example.formation.models.EtudiantEntity;
import org.springframework.data.domain.Page;

import java.util.List;

public interface EtudiantService {

    EtudiantResponseDto save(EtudiantRequestDto clientRequestDto);

    void delete(Long id);

    public EtudiantResponseDto archiverEtudiant(Long id);

    EtudiantResponseDto findById(Long id);

    EtudiantResponseDto update(EtudiantRequestDto clientRequestDto,Long id);


    Page<EtudiantResponseDto> findAll(int page, int size, String nom, String prenom, String statut, String sortBy);


    List<InscriptionEtudiantDto> getInscriptions(Long id);

    List<PresenceParEtudiantDto> getPresencesEtudiant(Long id);

    EtudiantEntity findEntityById(Long id);

    Page<EtudiantResponseDto> findByStatut(String statut, int page, int size);

//    Page<EtudiantResponseDto> findByDateCreationAfter(String date_creation, int page, int size);

    Page<EtudiantResponseDto> searchByNomOrPrenom(String query, int page, int size);

    List<EtudiantResponseDto> findByNumTel(String numTel);

}
