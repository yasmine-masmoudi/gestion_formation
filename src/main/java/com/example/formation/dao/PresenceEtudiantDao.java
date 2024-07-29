package com.example.formation.dao;

import com.example.formation.models.PresenceEtudiantEntity;
import com.example.formation.models.PresenceEtudiantKey;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PresenceEtudiantDao extends JpaRepository<PresenceEtudiantEntity, PresenceEtudiantKey> {
}
