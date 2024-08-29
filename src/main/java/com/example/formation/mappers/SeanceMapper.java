package com.example.formation.mappers;

import com.example.formation.dto.FormationResponseDTO;
import com.example.formation.dto.SeanceRequestDto;
import com.example.formation.dto.SeanceResponseDto;
import com.example.formation.models.FormationEntity;
import com.example.formation.models.SeanceEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.Mappings;
import org.mapstruct.factory.Mappers;

import java.util.List;

//@Mapper(componentModel = "spring")
public interface SeanceMapper {

    SeanceMapper INSTANCE = Mappers.getMapper(SeanceMapper.class);;

    @Mappings({
            @Mapping(source = "formateurId", target = "formateur.id"),
            @Mapping(source = "instanceFormationId", target = "instanceFormation.id"),
            @Mapping(source = "salleId", target = "salle.id")
    })
    SeanceEntity toEntity(SeanceRequestDto dto);

    @Mappings({
            @Mapping(source = "formateur.id", target = "formateurId"),
            @Mapping(source = "instanceFormation.id", target = "instanceFormationId"),
            @Mapping(source = "salle.id", target = "salleId")
    })
    SeanceResponseDto toResponse(SeanceEntity entity);
    List<SeanceResponseDto> toResponseDtoList(List<SeanceEntity> SeanceEntities);
    void updateSeanceEntityFromDto(SeanceRequestDto seanceRequestDto, @MappingTarget SeanceEntity seanceEntity);
}
