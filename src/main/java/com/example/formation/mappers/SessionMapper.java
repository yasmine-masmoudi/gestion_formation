package com.example.formation.mappers;

import com.example.formation.dto.SessionRequestDto;
import com.example.formation.dto.SessionResponseDto;
import com.example.formation.mappers.InstanceFormationMapper;
import com.example.formation.models.SessionEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = InstanceFormationMapper.class)
public interface SessionMapper {

    @Mapping(target = "instancesFormation", source = "instancesFormation")
    SessionEntity toEntity(SessionRequestDto dto);

    @Mapping(target = "instancesFormation", source = "instancesFormation")
    SessionResponseDto toDto(SessionEntity entity);
}
