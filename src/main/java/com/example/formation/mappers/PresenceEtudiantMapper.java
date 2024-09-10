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
}
