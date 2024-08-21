package com.example.formation.mappers;

import com.example.formation.models.MatiereEntity;
import org.mapstruct.Mapper;
import java.util.List;

@Mapper(componentModel = "spring")
public interface MatiereMapper {

    MatiereEntity toEntity(Long id);

    List<MatiereEntity> toEntityList(List<Long> ids);
}