package com.example.formation.mappers;

import com.example.formation.dto.InscriptionEtudiantDto;
import com.example.formation.dto.PresenceParEtudiantDto;
import com.example.formation.models.InscriptionEntity;
import com.example.formation.models.PresenceEtudiantEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import java.util.List;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface InscriptionEtudiantMapper {

    @Mapping(source = "id.inst_formation_id", target = "instFormationId")
    @Mapping(source = "id.etudiant_id", target = "etudiantId")
    @Mapping(source = "montantComplet", target = "montantComplet")
    @Mapping(source = "som_tranches", target = "somTranches")
    @Mapping(source = "instanceFormation.formation.titre", target = "nomFormation")
    @Mapping(source = "instanceFormation.prix", target = "prixFormation")
    @Mapping(source = "instanceFormation.debut", target = "debutFormation")
    @Mapping(source = "instanceFormation.fin", target = "finFormation")
    @Mapping(source = "etudiant.presencesEtudiants", target = "presences", qualifiedByName = "mapPresences")
    InscriptionEtudiantDto toDto(InscriptionEntity inscriptionEntity);

    // Méthode de mappage des présences de l'étudiant
    @Named("mapPresences")
    default List<PresenceParEtudiantDto> mapPresences(List<PresenceEtudiantEntity> presences) {
        return presences.stream()
                .map(presence -> new PresenceParEtudiantDto(
                        presence.getSeance().getId(),
                        presence.getSeance().getTitle(),
                        presence.getSeance().getDate_seance(), // Formatage à ajuster si nécessaire
                        presence.getSeance().getStart(),
                        presence.getSeance().getEnd(),
                        presence.isPresence()
                ))
                .collect(Collectors.toList());
    }
}
