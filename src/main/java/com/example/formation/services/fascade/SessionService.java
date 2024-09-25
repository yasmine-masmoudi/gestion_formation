package com.example.formation.services.fascade;

import com.example.formation.dto.SessionRequestDto;
import com.example.formation.dto.SessionResponseDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.LocalDate;
import java.util.List;

public interface SessionService {

    // Méthode pour créer une nouvelle session
    SessionResponseDto save(SessionRequestDto sessionRequestDto);

    // Méthode pour mettre à jour une session existante
    SessionResponseDto update(SessionRequestDto sessionRequestDto, Long id);

    // Méthode pour supprimer une session par son ID
    void delete(Long id);

    // Méthode pour trouver une session par son ID
    SessionResponseDto findById(Long id);

    // Méthode pour archiver une session (changer son statut à "archived")
    SessionResponseDto archiver(Long id);

    // Méthode pour trouver toutes les sessions archivées
    List<SessionResponseDto> findArchived();

    // Méthode pour mettre à jour le statut des sessions planifiées
    void updateSessionStatus();

    // Méthode pour trouver toutes les sessions avec filtrage et pagination
    Page<SessionResponseDto> findAll(String statut, LocalDate debutAfter, LocalDate finBefore, Pageable pageable);

    // Méthode pour trouver toutes les sessions courantes
    List<SessionResponseDto> findCurrentSessions();

    // Méthode pour mettre à jour les métriques d'une session
    void updateSessionMetrics(Long sessionId);
}
