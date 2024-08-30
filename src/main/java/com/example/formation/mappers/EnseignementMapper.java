 package com.example.formation.mappers;

import com.example.formation.dto.EnseignementRequestDto;
import com.example.formation.dto.EnseignementResponseDto;
import com.example.formation.models.EnseignementEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.factory.Mappers;

@Mapper
public interface EnseignementMapper {
    EnseignementMapper INSTANCE = Mappers.getMapper(EnseignementMapper.class);

    @Mapping(source = "instanceFormation.id", target = "instanceFormationId")
    @Mapping(source = "formateur.id", target = "formateurId")
    @Mapping(source = "matiere.id", target = "matiereId")
    @Mapping(source = "instanceFormation.formation.titre", target = "instanceFormationNom")
    @Mapping(source = "formateur.nom", target = "formateurNom")
    @Mapping(source = "matiere.nom", target = "matiereNom")
    @Mapping(source = "instanceFormation.date_creation", target = "date_creation")
    @Mapping(source = "instanceFormation.date_modification", target = "date_modification")
    @Mapping(source = "instanceFormation.date_archivage", target = "date_archivage")
    EnseignementResponseDto toEnseignementResponseDto(EnseignementEntity enseignementEntity);

    @Mapping(source = "instanceFormationId", target = "instanceFormation.id")
    @Mapping(source = "formateurId", target = "formateur.id")
    @Mapping(source = "matiereId", target = "matiere.id")
    EnseignementEntity toEnseignementEntity(EnseignementRequestDto enseignementRequestDto);

    void updateEnseignementEntityFromDto(EnseignementRequestDto dto, @MappingTarget EnseignementEntity entity);
}
