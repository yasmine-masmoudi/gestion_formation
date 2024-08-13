package com.example.formation.dao;

import com.example.formation.models.InscriptionEntity;
import com.example.formation.models.InscriptionKey;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface InscriptionDao extends JpaRepository<InscriptionEntity , InscriptionKey> {
    Optional<InscriptionEntity> findById(InscriptionKey inscriptionId);
    List<InscriptionEntity> findByStatut(String statut);

    Optional<InscriptionEntity> findByEtudiantId(Long id);
}
