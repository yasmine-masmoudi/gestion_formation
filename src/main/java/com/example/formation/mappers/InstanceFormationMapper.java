package com.example.formation.mappers;

import com.example.formation.dto.InstanceFormationRequestDto;
import com.example.formation.dto.InstanceFormationResponseDto;
import com.example.formation.models.InstanceFormationEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.factory.Mappers;

import java.util.List;

//@Mapper//(componentModel = "spring", uses = {EnseignementMapper.class, InscriptionMapper.class, SeanceMapper.class})
public interface InstanceFormationMapper {

    InstanceFormationMapper INSTANCE = Mappers.getMapper(InstanceFormationMapper.class);

    // Mapping Entity -> ResponseDto
    @Mapping(source = "formation.id", target = "formationId")
    @Mapping(source = "formation.titre", target = "formationTitre")
    @Mapping(source = "session.id", target = "sessionId")
    @Mapping(source = "session.nom", target = "sessionNom")
    @Mapping(source = "enseignements", target = "enseignementDtos")
    @Mapping(source = "inscriptions", target = "inscriptionDtos")
    @Mapping(source = "seances", target = "seanceDtos")
    InstanceFormationResponseDto toResponseDto(InstanceFormationEntity entity);


    @Mapping(target = "id", ignore = true)
    @Mapping(target = "formation", ignore = true)  // Gérer la formation séparément si nécessaire
    @Mapping(target = "session", ignore = true)  // Gérer la session séparément si nécessaire
    @Mapping(target = "enseignements", ignore = true)  // Gérer les enseignements séparément
    @Mapping(target = "inscriptions", ignore = true)  // Gérer les inscriptions séparément
    @Mapping(target = "seances", ignore = true)  // Gérer les séances séparément
    InstanceFormationEntity toEntity(InstanceFormationRequestDto requestDto);


    List<InstanceFormationResponseDto> toResponseDtoList(List<InstanceFormationEntity> entities);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "formation", ignore = true)
    @Mapping(target = "session", ignore = true)
    @Mapping(target = "enseignements", ignore = true)
    @Mapping(target = "inscriptions", ignore = true)
    @Mapping(target = "seances", ignore = true)
    void updateEntityFromDto(InstanceFormationRequestDto requestDto, @MappingTarget InstanceFormationEntity entity);

    // Mapping ID -> Entity
    @Mapping(target = "id", source = "id")
    InstanceFormationEntity toEntity(Long id);


    List<InstanceFormationEntity> toEntityList(List<Long> ids);
}
