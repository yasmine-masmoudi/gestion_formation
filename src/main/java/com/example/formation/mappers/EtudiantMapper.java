package com.example.formation.mappers;

import com.example.formation.dto.*;
import com.example.formation.models.*;

import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper(componentModel = "spring")
public interface EtudiantMapper {

    EtudiantMapper INSTANCE = Mappers.getMapper(EtudiantMapper.class);

    // Conversion entre Etudiant et DTO
    EtudiantEntity toEntity(EtudiantRequestDto dto);
    EtudiantResponseDto toDto(EtudiantEntity entity);

    // Conversion entre InscriptionKey et InscriptionKeyDto
    InscriptionKeyDto toInscriptionKeyDto(InscriptionKey key);
    InscriptionKey toInscriptionKeyEntity(InscriptionKeyDto dto);

    // Conversion entre PresenceEtudiantKey et PresenceEtudiantKeyDto
    PresenceEtudiantKeyDto toPresenceEtudiantKeyDto(PresenceEtudiantKey key);
    PresenceEtudiantKey toPresenceEtudiantKeyEntity(PresenceEtudiantKeyDto dto);

    void updateEntityFromDto(EtudiantRequestDto dto, @MappingTarget EtudiantEntity entity);

    // Conversion des listes
    List<InscriptionKeyDto> toInscriptionKeyDtoList(List<InscriptionKey> keys);
    List<InscriptionKey> toInscriptionKeyEntityList(List<InscriptionKeyDto> dtos);

    List<PresenceEtudiantKeyDto> toPresenceEtudiantKeyDtoList(List<PresenceEtudiantKey> keys);
    List<PresenceEtudiantKey> toPresenceEtudiantKeyEntityList(List<PresenceEtudiantKeyDto> dtos);

    // Conversions entre entités et DTOs
    InscriptionEtudiantDto toInscriptionEtudiantDto(InscriptionEntity entity);
    List<InscriptionEtudiantDto> toInscriptionEtudiantDtoList(List<InscriptionEntity> entities);

    PresenceParEtudiantDto toPresenceParEtudiantDto(PresenceEtudiantEntity entity);
    List<PresenceParEtudiantDto> toPresenceParEtudiantDtoList(List<PresenceEtudiantEntity> entities);
}
