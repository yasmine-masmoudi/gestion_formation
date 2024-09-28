package com.example.formation.specifications;

import com.example.formation.models.EnseignementEntity;
import org.springframework.data.jpa.domain.Specification;

public class EnseignementSpecification {

    // Filtrer par statut
    public static Specification<EnseignementEntity> hasStatut(String statut) {
        return (root, query, criteriaBuilder) ->
                criteriaBuilder.equal(root.get("statut"), statut);
    }

    // Filtrer par date de création entre deux dates
    public static Specification<EnseignementEntity> dateCreationBetween(String startDate, String endDate) {
        return (root, query, criteriaBuilder) -> {
            if (startDate != null && endDate != null) {
                return criteriaBuilder.between(
                        criteriaBuilder.function("TO_DATE", String.class, root.get("date_creation"), criteriaBuilder.literal("YYYY-MM-DD")),
                        criteriaBuilder.literal(startDate),
                        criteriaBuilder.literal(endDate)
                );
            }
            return null;
        };
    }
}
