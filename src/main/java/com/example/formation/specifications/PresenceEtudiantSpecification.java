package com.example.formation.specifications;

import com.example.formation.models.PresenceEtudiantEntity;
import org.springframework.data.jpa.domain.Specification;

public class PresenceEtudiantSpecification {
    public static Specification<PresenceEtudiantEntity> hasPresence(boolean presence) {
        return (root, query, criteriaBuilder) ->
                criteriaBuilder.equal(root.get("presence"), presence);
    }

    public static Specification<PresenceEtudiantEntity> hasEtudiantId(Long etudiantId) {
        return (root, query, criteriaBuilder) ->
                criteriaBuilder.equal(root.get("etudiant").get("id"), etudiantId);
    }

    public static Specification<PresenceEtudiantEntity> hasSeanceId(Long seanceId) {
        return (root, query, criteriaBuilder) ->
                criteriaBuilder.equal(root.get("seance").get("id"), seanceId);
    }
}
