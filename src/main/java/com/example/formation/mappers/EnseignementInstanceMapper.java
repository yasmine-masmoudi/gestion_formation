package com.example.formation.mappers;
import com.example.formation.dto.EnseignementInstanceDto;
import com.example.formation.models.EnseignementEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

@Mapper(componentModel = "spring")
public interface EnseignementInstanceMapper {

    @Mappings({
            @Mapping(source = "instanceFormation.id", target = "instanceformationId"),
            @Mapping(source = "matiere.id", target = "matiereId"),
            @Mapping(source = "formateur.id", target = "formateurId"),
            @Mapping(source = "formateur.nom", target = "formateurNom"),
            @Mapping(source = "formateur.prenom", target = "formateurPrenom"),
            @Mapping(source = "matiere.nom", target = "matiereNom"),
            @Mapping(source = "nbre_heures ", target = "nbreHeures"),
            @Mapping(source = "prix_heures", target = "prixHeures")
    })
    EnseignementInstanceDto toDto(EnseignementEntity enseignementEntity);

    @Mappings({
            @Mapping(source = "instanceformationId", target = "instanceFormation.id"),
            @Mapping(source = "matiereId", target = "matiere.id"),
            @Mapping(source = "formateurId", target = "formateur.id"),
            @Mapping(source = "matiereNom", target = "matiere.nom"),
            @Mapping(source = "nbreHeures", target = "nbre_heures"),
            @Mapping(source = "prixHeures", target = "prix_heures")
    })
    EnseignementEntity toEntity(EnseignementInstanceDto enseignementInstanceDto);
}
