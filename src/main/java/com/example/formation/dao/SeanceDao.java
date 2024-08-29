package com.example.formation.dao;

import com.example.formation.models.FormationEntity;
import com.example.formation.models.MatiereEntity;
import com.example.formation.models.SeanceEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SeanceDao extends JpaRepository<SeanceEntity,Long> {
    List<SeanceEntity> findSeanceByStatut(String statut);
}
