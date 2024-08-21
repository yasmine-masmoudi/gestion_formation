package com.example.formation.dto;

import com.example.formation.models.EnseignementEntity;
import com.example.formation.models.FormationEntity;
import lombok.Data;

import java.util.List;
@Data
public class MatiereResponseDto {
    private Long id;
    private String nom;
    private List<EnseignementEntity> enseignements;
    private List<FormationEntity> formations;
}
