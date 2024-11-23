package com.example.formation.dao;

import com.example.formation.models.CreditEntity;
import com.example.formation.models.EnseignementEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.List;
import java.util.Optional;

public interface CreditDao extends JpaRepository<CreditEntity,Long> , JpaSpecificationExecutor<CreditEntity> {
    // Custom method to find credits by the formateur's ID through the enseignement
    Page<CreditEntity> findByEnseignement_Formateur_Id(Long formateurId, Pageable pageable);
    Page<CreditEntity> findByStatut(String statut,Pageable pageable);
    Optional<CreditEntity> findByEnseignement(EnseignementEntity enseignement);

}
