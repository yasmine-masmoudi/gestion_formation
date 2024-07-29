package com.example.formation.dao;

import com.example.formation.models.FormateurEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface FormateurDao extends JpaRepository<FormateurEntity,Long>{
    List<FormateurEntity> findByStatut(String statut);

}