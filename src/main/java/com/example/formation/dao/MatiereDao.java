package com.example.formation.dao;

import com.example.formation.models.FormationEntity;
import com.example.formation.models.MatiereEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MatiereDao extends JpaRepository<MatiereEntity,Long> {
}
