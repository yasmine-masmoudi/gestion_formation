package com.example.formation.dao;

import com.example.formation.models.EnseignementEntity;
import com.example.formation.models.EnseignementKey;
import com.example.formation.models.FormateurEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EnseignementDao extends JpaRepository<EnseignementEntity, EnseignementKey> {
    List<EnseignementEntity> findByStatut(String statut);
    List<EnseignementEntity> findByFormateurId(Long formateurId);
}
