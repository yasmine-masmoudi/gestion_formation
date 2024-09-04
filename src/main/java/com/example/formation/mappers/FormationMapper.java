package com.example.formation.mappers;

import com.example.formation.dto.FormationRequestDto;
import com.example.formation.dto.FormationResponseDTO;
import com.example.formation.dto.MatiereResponseDto;
import com.example.formation.models.FormationEntity;
import com.example.formation.models.InstanceFormationEntity;
import com.example.formation.models.MatiereEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.Named;
import org.mapstruct.factory.Mappers;

import java.util.List;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring",uses = {InstanceFormationMapper.class,MatiereMapper.class})
public interface FormationMapper {

    FormationMapper INSTANCE = Mappers.getMapper(FormationMapper.class);

    @Mapping(source = "instanceFormationIds", target = "instancesFormation")
    @Mapping(target = "matieres", source ="matiere")

    FormationEntity toEntity(FormationRequestDto dto);


    @Mapping(target = "instancesFormation", source = " instancesFormation")
    FormationResponseDTO toResponseDto(FormationEntity entity);

    void updateFormationFromDto(FormationRequestDto dto, @MappingTarget FormationEntity entity);



    List<FormationResponseDTO> toResponseDtoList(List<FormationEntity> formationEntities);
    @Named("idsToInstances")
    default List<InstanceFormationEntity> idsToInstances(List<Long> ids) {
        return ids.stream()
                .map(id -> {
                    InstanceFormationEntity instance = new InstanceFormationEntity();
                    instance.setId(id);
                    return instance;
                })
                .collect(Collectors.toList());
    }
    @Named("instancesToIds")
    default List<Long> instancesToIds(List<InstanceFormationEntity> instances) {
        return instances.stream()
                .map(InstanceFormationEntity::getId)
                .collect(Collectors.toList());
    }
}
