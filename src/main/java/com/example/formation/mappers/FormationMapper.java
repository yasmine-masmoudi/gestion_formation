package com.example.formation.mappers;

import com.example.formation.dto.FormationRequestDto;
import com.example.formation.dto.FormationResponseDTO;
import com.example.formation.models.FormationEntity;
import com.example.formation.models.InstanceFormationEntity;
import com.example.formation.models.MatiereEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.factory.Mappers;

import java.util.List;
import java.util.stream.Collectors;

//@Mapper(componentModel = "spring", uses = {InstanceFormationMapper.class, MatiereMapper.class})
public interface FormationMapper {

    FormationMapper INSTANCE = Mappers.getMapper(FormationMapper.class);

    // Mapping FormationRequestDto to FormationEntity
    @Mapping(target = "instancesFormation", source = "instanceFormationIds")
    @Mapping(target = "matieres", source = "matiereIds")
    FormationEntity toEntity(FormationRequestDto dto);

    // Mapping FormationEntity to FormationResponseDTO
    @Mapping(source = "id", target = "id")
    @Mapping(source = "titre", target = "titre")
    @Mapping(source = "niveau", target = "niveau")
    @Mapping(source = "description", target = "description")
    @Mapping(source = "date_creation", target = "dateCreation")
    @Mapping(source = "date_modification", target = "dateModification")
    @Mapping(source = "date_archivage", target = "dateArchivage")
    FormationResponseDTO toResponseDto(FormationEntity entity);

    // Updating FormationEntity from FormationRequestDto
    @Mapping(target = "instancesFormation", source = "instanceFormationIds")
    @Mapping(target = "matieres", source = "matiereIds")
    void updateFormationFromDto(FormationRequestDto dto, @MappingTarget FormationEntity entity);

    // Custom mapping methods for converting between List<Long> and List<InstanceFormationEntity> or MatiereEntity
    default List<Long> mapToIds(List<InstanceFormationEntity> entities) {
        return entities != null ? entities.stream()
                .map(InstanceFormationEntity::getId)
                .collect(Collectors.toList()) : null;
    }

    default List<InstanceFormationEntity> mapToInstanceEntities(List<Long> ids) {
        return ids != null ? ids.stream()
                .map(id -> {
                    InstanceFormationEntity instance = new InstanceFormationEntity();
                    instance.setId(id);
                    return instance;
                })
                .collect(Collectors.toList()) : null;
    }

    default List<Long> mapToMatiereIds(List<MatiereEntity> entities) {
        return entities != null ? entities.stream()
                .map(MatiereEntity::getId)
                .collect(Collectors.toList()) : null;
    }

    default List<MatiereEntity> mapToMatiereEntities(List<Long> ids) {
        return ids != null ? ids.stream()
                .map(id -> {
                    MatiereEntity matiere = new MatiereEntity();
                    matiere.setId(id);
                    return matiere;
                })
                .collect(Collectors.toList()) : null;
    }

    List<FormationResponseDTO> toResponseDtoList(List<FormationEntity> formationEntities);
}
