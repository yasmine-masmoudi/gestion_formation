package com.example.formation.mappers;

import com.example.formation.dto.TrancheRequestDto;
import com.example.formation.dto.TrancheResponseDto;
import com.example.formation.models.TrancheEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface TrancheMapper {

    // Convertir TrancheRequestDto en TrancheEntity
    @Mapping(source = "inscriptionId", target = "inscription.id")
    TrancheEntity toEntity(TrancheRequestDto dto);

    // Convertir TrancheEntity en TrancheResponseDto
    @Mapping(source = "inscription.id", target = "inscriptionId")
    @Mapping(source = "inscription.etudiant.id", target = "idEtudiant")
    @Mapping(source = "inscription.etudiant.nom", target = "nom")
    @Mapping(source = "inscription.etudiant.prenom", target = "prenom")
    TrancheResponseDto toDto(TrancheEntity entity);

    // Mettre à jour un TrancheEntity existant à partir d'un TrancheRequestDto
    @Mapping(source = "inscriptionId", target = "inscription.id")
    void updateEntityFromDto(TrancheRequestDto trancheRequestDto, @MappingTarget TrancheEntity trancheEntity);
}
