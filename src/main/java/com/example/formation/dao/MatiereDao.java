package com.example.formation.dao;

import com.example.formation.models.FormationEntity;
import com.example.formation.models.MatiereEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface MatiereDao extends JpaRepository<MatiereEntity,Long> {
    @Override
    Optional<MatiereEntity> findBynom(String nom);
}
