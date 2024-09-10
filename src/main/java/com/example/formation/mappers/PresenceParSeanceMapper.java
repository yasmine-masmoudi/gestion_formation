package com.example.formation.mappers;

import com.example.formation.dto.PresenceParSeanceDto;
import com.example.formation.models.PresenceEtudiantEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface PresenceParSeanceMapper {

    @Mapping(source = "etudiant.id", target = "etudiantId")
    @Mapping(source = "etudiant.nom", target = "etudiantNom")
    @Mapping(source = "etudiant.prenom", target = "etudiantPrenom")
    @Mapping(source = "presence", target = "presence")
    @Mapping(source = "seance.title", target = "seanceTitle")
    @Mapping(source = "seance.date_seance", target = "seanceDate")
    @Mapping(source = "seance.start", target = "seanceStart")
    @Mapping(source = "seance.end", target = "seanceEnd")
    PresenceParSeanceDto toDto(PresenceEtudiantEntity entity);
}
