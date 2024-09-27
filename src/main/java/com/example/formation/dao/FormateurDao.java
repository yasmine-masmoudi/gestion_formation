package com.example.formation.dao;

import com.example.formation.models.EtudiantEntity;
import com.example.formation.models.FormateurEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.List;

public interface FormateurDao extends JpaRepository<FormateurEntity,Long>, JpaSpecificationExecutor<FormateurEntity> {
    List<FormateurEntity> findByStatut(String statut);

}