package com.example.formation.mappers;

import com.example.formation.dto.PresenceEtudiantRequestDto;
import com.example.formation.dto.PresenceParEtudiantDto;
import com.example.formation.dto.PresenceParSeanceDto;
import com.example.formation.models.PresenceEtudiantEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper
public interface PresenceEtudiantMapper {
    PresenceEtudiantEntity toEntity(PresenceEtudiantRequestDto dto);

    @Mapping(source = "seance.id", target = "seanceId")
    @Mapping(source = "seance.title", target = "seanceTitle")
    @Mapping(source = "seance.date_seance", target = "seanceDate")
    @Mapping(source = "seance.start", target = "seanceStart")
    @Mapping(source = "seance.end", target = "seanceEnd")
    @Mapping(source = "presence", target = "presence") // Ensure presence field is mapped
    PresenceParEtudiantDto toDto(PresenceEtudiantEntity entity);

    @Mapping(source = "etudiant.id", target = "etudiantId")
    @Mapping(source = "etudiant.nom", target = "etudiantNom")
    @Mapping(source = "etudiant.prenom", target = "etudiantPrenom")
    @Mapping(source = "seance.title", target = "seanceTitle")
    @Mapping(source = "seance.date_seance", target = "seanceDate")
    @Mapping(source = "seance.start", target = "seanceStart")
    @Mapping(source = "seance.end", target = "seanceEnd")
    @Mapping(source = "presence", target = "presence") // Ensure presence field is mapped
    PresenceParSeanceDto toDtoForSeance(PresenceEtudiantEntity entity);
}
