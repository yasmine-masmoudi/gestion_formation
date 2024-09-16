package com.example.formation.dao;

import com.example.formation.models.InscriptionEntity;
import com.example.formation.models.InscriptionKey;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.List;
import java.util.Optional;

public interface InscriptionDao extends JpaRepository<InscriptionEntity , InscriptionKey>, JpaSpecificationExecutor<InscriptionEntity> {
    Optional<InscriptionEntity> findById(InscriptionKey inscriptionId);
    List<InscriptionEntity> findByStatut(String statut);
    Page<InscriptionEntity> findAll(Specification<InscriptionEntity> spec, Pageable pageable);
    Optional<InscriptionEntity> findByEtudiantId(Long id);
}
