package com.example.formation.dao;

import com.example.formation.models.MatiereEntity;
import com.example.formation.models.SeanceEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SeanceDao extends JpaRepository<SeanceEntity,Long> {
}
