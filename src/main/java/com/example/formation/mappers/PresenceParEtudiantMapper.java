package com.example.formation.mappers;

import com.example.formation.dto.PresenceParEtudiantDto;
import com.example.formation.models.PresenceEtudiantEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface PresenceParEtudiantMapper {

    @Mapping(source = "seance.id", target = "seanceId")
    @Mapping(source = "seance.title", target = "seanceTitle")
    @Mapping(source = "seance.date_seance", target = "seanceDate")
    @Mapping(source = "seance.start", target = "seanceStart")
    @Mapping(source = "seance.end", target = "seanceEnd")
    @Mapping(source = "presence", target = "presence")
    PresenceParEtudiantDto toDto(PresenceEtudiantEntity entity);
}
