package com.example.formation.dao;

import com.example.formation.models.SessionEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface SessionDao extends JpaRepository<SessionEntity, Long>, JpaSpecificationExecutor<SessionEntity> {

    // Trouver toutes les sessions par statut
    List<SessionEntity> findByStatut(String statut);

    // Trouver toutes les sessions courantes
    @Query("SELECT s FROM SessionEntity s WHERE s.debut <= :now AND s.fin >= :now")
    List<SessionEntity> findCurrentSessions(@Param("now") LocalDate now);
}
