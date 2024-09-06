package com.example.formation.services.fascade;

import com.example.formation.dto.SessionRequestDto;
import com.example.formation.dto.SessionResponseDto;

import java.util.List;

public interface SessionService {
    SessionResponseDto save(SessionRequestDto sessionRequestDto);
    SessionResponseDto update(SessionRequestDto sessionRequestDto, Long id);
    void delete(Long id);
    List<SessionResponseDto> findAll();
    SessionResponseDto findById(Long id);
    SessionResponseDto archiver(Long id);
    List<SessionResponseDto> findArchived();
    void updateSessionStatus();
    List<SessionResponseDto> findByStatut(String statut);
    List<SessionResponseDto> findCurrentSessions();
    void updateSessionMetrics(Long sessionId);
}
