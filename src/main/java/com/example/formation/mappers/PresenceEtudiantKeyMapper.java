package com.example.formation.mappers;

import com.example.formation.dto.PresenceEtudiantKeyDto;
import com.example.formation.models.PresenceEtudiantKey;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PresenceEtudiantKeyMapper {

    PresenceEtudiantKeyDto toDto(PresenceEtudiantKey key);

    PresenceEtudiantKey toEntity(PresenceEtudiantKeyDto dto);
}
