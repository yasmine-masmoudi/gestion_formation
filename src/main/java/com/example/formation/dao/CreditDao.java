package com.example.formation.dao;

import com.example.formation.models.CreditEntity;
import com.example.formation.models.EnseignementEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CreditDao extends JpaRepository<CreditEntity,Long> {
    // Custom method to find credits by the formateur's ID through the enseignement
    List<CreditEntity> findByEnseignement_Formateur_Id(Long formateurId);
    List<CreditEntity> findByStatut(String statut);
    Optional<CreditEntity> findByEnseignement(EnseignementEntity enseignement);

}
