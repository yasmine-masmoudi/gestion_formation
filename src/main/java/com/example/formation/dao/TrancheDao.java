package com.example.formation.dao;

import com.example.formation.models.TrancheEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.List;

public interface TrancheDao extends JpaRepository<TrancheEntity,Long>, JpaSpecificationExecutor<TrancheEntity> {
    List<TrancheEntity> findByStatut(String statut);
    Page<TrancheEntity> findByStatut(String statut, Pageable pageable);

}
