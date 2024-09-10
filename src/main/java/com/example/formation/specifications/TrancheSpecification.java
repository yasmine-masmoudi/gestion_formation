package com.example.formation.specifications;

import com.example.formation.models.TrancheEntity;
import org.springframework.data.jpa.domain.Specification;

public class TrancheSpecification {

    public static Specification<TrancheEntity> hasStatut(String statut) {
        return (root, query, criteriaBuilder) ->
                criteriaBuilder.equal(root.get("statut"), statut);
    }

    public static Specification<TrancheEntity> hasValeur(Double valeur) {
        return (root, query, criteriaBuilder) ->
                criteriaBuilder.equal(root.get("valeur"), valeur);
    }

    public static Specification<TrancheEntity> hasType(String type) {
        return (root, query, criteriaBuilder) ->
                criteriaBuilder.equal(root.get("type"), type);
    }

    // Ajoute d'autres critères de filtrage si nécessaire
}
