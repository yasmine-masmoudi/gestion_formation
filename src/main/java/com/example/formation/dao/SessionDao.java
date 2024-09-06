package com.example.formation.dao;

import com.example.formation.dto.SessionResponseDto;
import com.example.formation.models.SessionEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SessionDao extends JpaRepository<SessionEntity, Long> {
    List<SessionEntity> findByStatut(String statut);
}
