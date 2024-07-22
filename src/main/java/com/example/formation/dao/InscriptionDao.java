package com.example.formation.dao;

import com.example.formation.models.InscriptionEntity;
import com.example.formation.models.InscriptionKey;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface InscriptionDao extends JpaRepository<InscriptionEntity , InscriptionKey> {
    Optional<Object> findById(Long inscriptionId);
}
