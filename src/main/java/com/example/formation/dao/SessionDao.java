package com.example.formation.dao;

import com.example.formation.models.SessionEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SessionDao extends JpaRepository<SessionEntity, Long> {
}
