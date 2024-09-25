package com.example.formation.services.fascade;

import com.example.formation.dto.*;
import com.example.formation.models.EtudiantEntity;
import org.springframework.data.domain.Page;

import java.util.List;

public interface EtudiantService {

    // Sauvegarder un étudiant
    EtudiantResponseDto save(EtudiantRequestDto etudiantRequestDto);

    // Supprimer un étudiant
    void delete(Long id);

    // Archiver un étudiant
    EtudiantResponseDto archiverEtudiant(Long id);

    // Trouver un étudiant par son ID
    EtudiantResponseDto findById(Long id);

    // Mettre à jour un étudiant
    EtudiantResponseDto update(EtudiantRequestDto etudiantRequestDto, Long id);

    // Trouver tous les étudiants avec pagination et filtres dynamiques
    Page<EtudiantResponseDto> findAll(int page, int size, String nom, String prenom, String statut, String sortBy);

    // Récupérer les inscriptions d'un étudiant
    List<InscriptionEtudiantDto> getInscriptions(Long id);

    // Récupérer les présences d'un étudiant
    List<PresenceParEtudiantDto> getPresencesEtudiant(Long id);

    // Rechercher des étudiants par statut avec pagination
    Page<EtudiantResponseDto> findByStatut(String statut, int page, int size);

    // Rechercher des étudiants par nom ou prénom avec pagination
    Page<EtudiantResponseDto> searchByNomOrPrenom(String query, int page, int size);

    // Rechercher un étudiant par numéro de téléphone
    List<EtudiantResponseDto> findByNumTel(String numTel);
}
