package com.example.formation.mappers;

import com.example.formation.dto.TrancheRequestDto;
import com.example.formation.dto.TrancheResponseDto;
import com.example.formation.models.TrancheEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface TrancheMapper {

    @Mapping(source = "inscriptionId", target = "inscription.id")
    TrancheEntity toEntity(TrancheRequestDto dto);

    @Mapping(source = "inscription.id", target = "inscriptionId")
    TrancheResponseDto toDto(TrancheEntity entity);

    void updateEntityFromDto(TrancheRequestDto trancheRequestDto, @MappingTarget TrancheEntity trancheEntity);
}
