package com.example.formation.mappers;

import com.example.formation.dto.EnseignementFormateurDto;
import com.example.formation.models.EnseignementEntity;
import com.example.formation.models.FormateurEntity;
import com.example.formation.models.InstanceFormationEntity;
import com.example.formation.models.MatiereEntity;
import com.example.formation.models.FormationEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.Mappings;

@Mapper(componentModel = "spring")
public interface EnseignementFormateurMapper {

    @Mappings({
            @Mapping(source = "formateur.id", target = "formateurId"),
            @Mapping(source = "instanceFormation.id", target = "instanceformationId"),
            @Mapping(source = "matiere.id", target = "matiereId"),
            @Mapping(source = "instanceFormation.formation.id", target = "formatinonId"),
            @Mapping(source = "matiere.nom", target = "matiereNom"),
            @Mapping(source = "nbre_heures", target = "nbreHeures"),
            @Mapping(source = "prix_heures", target = "prixHeures"),
            @Mapping(source = "instanceFormation.formation.titre", target = "nomFormation"),
            @Mapping(source = "instanceFormation.debut", target = "debutInstance"),
            @Mapping(source = "instanceFormation.fin", target = "finInstance")
    })
    EnseignementFormateurDto toDto(EnseignementEntity enseignementEntity);

    @Mappings({
            @Mapping(source = "formateurId", target = "formateur.id"),
            @Mapping(source = "instanceformationId", target = "instanceFormation.id"),
            @Mapping(source = "matiereId", target = "matiere.id"),
            @Mapping(source = "formatinonId", target = "instanceFormation.formation.id"),
            @Mapping(source = "matiereNom", target = "matiere.nom"),
            @Mapping(source = "nbreHeures", target = "nbre_heures"),
            @Mapping(source = "prixHeures", target = "prix_heures"),
            @Mapping(source = "nomFormation", target = "instanceFormation.formation.titre"),
            @Mapping(source = "debutInstance", target = "instanceFormation.debut"),
            @Mapping(source = "finInstance", target = "instanceFormation.fin")
    })
    EnseignementEntity toEntity(EnseignementFormateurDto enseignementFormateurDto);
    @Mappings({
            @Mapping(source = "instanceformationId", target = "instanceFormation.id"),
            @Mapping(source = "formateurId", target = "formateur.id"),
            @Mapping(source = "matiereId", target = "matiere.id"),
            @Mapping(source = "nbreHeures", target = "nbre_heures"),
            @Mapping(source = "prixHeures", target = "prix_heures")
    })
    void updateEntityFromDto(EnseignementFormateurDto dto, @MappingTarget EnseignementEntity entity);
}
