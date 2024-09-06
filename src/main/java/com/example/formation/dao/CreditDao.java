package com.example.formation.dao;

import com.example.formation.models.CreditEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CreditDao extends JpaRepository<CreditEntity,Long> {
}
