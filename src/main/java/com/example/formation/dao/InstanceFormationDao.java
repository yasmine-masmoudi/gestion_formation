package com.example.formation.dao;

import com.example.formation.models.EtudiantEntity;
import com.example.formation.models.InstanceFormationEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InstanceFormationDao extends JpaRepository<InstanceFormationEntity,Long> {
}
