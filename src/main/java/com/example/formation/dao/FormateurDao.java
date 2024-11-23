package com.example.formation.dao;

import com.example.formation.models.EtudiantEntity;
import com.example.formation.models.FormateurEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.List;

public interface FormateurDao extends JpaRepository<FormateurEntity,Long>, JpaSpecificationExecutor<FormateurEntity> {
    Page<FormateurEntity> findByStatut(String statut, Pageable pageable);

}