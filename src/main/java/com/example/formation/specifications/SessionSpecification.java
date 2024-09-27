package com.example.formation.specifications;

import com.example.formation.models.SessionEntity;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDate;

public class SessionSpecification {

    public static Specification<SessionEntity> hasStatut(String statut) {
        return (root, query, criteriaBuilder) ->
                criteriaBuilder.equal(root.get("statut"), statut);
    }

    public static Specification<SessionEntity> hasDebutAfter(LocalDate date) {
        return (root, query, criteriaBuilder) ->
                criteriaBuilder.greaterThan(root.get("debut"), date);
    }

    public static Specification<SessionEntity> hasFinBefore(LocalDate date) {
        return (root, query, criteriaBuilder) ->
                criteriaBuilder.lessThan(root.get("fin"), date);
    }

    public static Specification<SessionEntity> isActive() {
        return (root, query, criteriaBuilder) -> {
            LocalDate now = LocalDate.now();
            return criteriaBuilder.and(
                    criteriaBuilder.lessThanOrEqualTo(root.get("debut"), now),
                    criteriaBuilder.greaterThanOrEqualTo(root.get("fin"), now)
            );
        };
    }
}
