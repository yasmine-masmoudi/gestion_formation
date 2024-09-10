package com.example.formation.mappers;

import com.example.formation.dto.EnseignementRequestDto;
import com.example.formation.models.EnseignementEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

@Mapper(componentModel = "spring")
public interface EnseignementRequestMapper {

    @Mappings({
            @Mapping(source = "instanceFormation.id", target = "instanceFormationId"),
            @Mapping(source = "formateur.id", target = "formateurId"),
            @Mapping(source = "matiere.id", target = "matiereId"),
            @Mapping(source = "nbre_heures", target = "nbreHeures"),
            @Mapping(source = "prix_heures", target = "prixHeures")
    })
    EnseignementRequestDto toDto(EnseignementEntity enseignementEntity);

    @Mappings({
            @Mapping(source = "instanceFormationId", target = "instanceFormation.id"),
            @Mapping(source = "formateurId", target = "formateur.id"),
            @Mapping(source = "matiereId", target = "matiere.id"),
            @Mapping(source = "nbreHeures", target = "nbre_heures"),
            @Mapping(source = "prixHeures", target = "prix_heures")
    })
    EnseignementEntity toEntity(EnseignementRequestDto enseignementRequestDto);
}
