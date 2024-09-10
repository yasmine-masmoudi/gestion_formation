package com.example.formation.mappers;

import com.example.formation.dto.EnseignementKeyDto;
import com.example.formation.models.EnseignementKey;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

@Mapper(componentModel = "spring")
public interface EnseignementKeyMapper {

    @Mappings({
            @Mapping(source = "formateurId", target = "formateur_id"),
            @Mapping(source = "instanceformationId", target = "inst_formation_id"),
            @Mapping(source = "matiereId", target = "matiere_id")
    })
    EnseignementKey toEntity(EnseignementKeyDto enseignementKeyDto);

    @Mappings({
            @Mapping(source = "formateur_id", target = "formateurId"),
            @Mapping(source = "inst_formation_id", target = "instanceformationId"),
            @Mapping(source = "matiere_id", target = "matiereId")
    })
    EnseignementKeyDto toDto(EnseignementKey enseignementKey);
}
