package com.example.formation.dao;

import com.example.formation.models.EnseignementEntity;
import com.example.formation.models.EnseignementKey;
import com.example.formation.models.FormateurEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.List;

public interface EnseignementDao extends JpaRepository<EnseignementEntity, EnseignementKey> , JpaSpecificationExecutor<EnseignementEntity> {
    Page<EnseignementEntity> findByStatut(String statut, Pageable pageable);
    Page<EnseignementEntity> findByFormateurId(Long formateurId,Pageable pageable);
}
