package com.example.formation.dao;

import com.example.formation.models.EtudiantEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EtudiantDao extends JpaRepository<EtudiantEntity,Long>, JpaSpecificationExecutor<EtudiantEntity> {

    List<EtudiantEntity> findByNumTel(String numTel);
    Page<EtudiantEntity> findByStatut(String statut, Pageable pageable);
//    Page<EtudiantEntity> findByDateCreationAfter(String date_creation, Pageable pageable);
    Page<EtudiantEntity> findByNomContainingOrPrenomContaining(String nom, String prenom, Pageable pageable);
    List<EtudiantEntity> findByNumTelContaining(String numTel);

}
