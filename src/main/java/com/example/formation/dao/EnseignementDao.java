package com.example.formation.dao;

import com.example.formation.models.EnseignementEntity;
import com.example.formation.models.FormateurEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EnseignementDao extends JpaRepository<EnseignementEntity,Long> {
    List<EnseignementEntity> findByStatut(String statut);
}
