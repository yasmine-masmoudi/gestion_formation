package com.example.formation.dao;

import com.example.formation.models.TrancheEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TrancheDao extends JpaRepository<TrancheEntity,Long> {
    List<TrancheEntity> findByStatut(String statut);
}
