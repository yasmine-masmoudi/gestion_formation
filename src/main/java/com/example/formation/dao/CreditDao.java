package com.example.formation.dao;

import com.example.formation.models.CreditEntity;
import com.example.formation.models.EnseignementEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CreditDao extends JpaRepository<CreditEntity,Long> {
    // Custom method to find credits by the formateur's ID through the enseignement
    List<CreditEntity> findByEnseignement_Formateur_Id(Long formateurId);
    List<CreditEntity> findByStatut(String statut);
}
