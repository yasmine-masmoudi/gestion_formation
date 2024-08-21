package com.example.formation.mappers;

import com.example.formation.dto.SessionRequestDto;
import com.example.formation.dto.SessionResponseDto;
import com.example.formation.models.SessionEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface SessionMapper {
    SessionEntity toEntity(SessionRequestDto dto);
    SessionResponseDto toDto(SessionEntity entity);
}
