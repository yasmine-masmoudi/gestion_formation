package com.example.formation.specifications;
import com.example.formation.models.CreditEntity;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import org.springframework.data.jpa.domain.Specification;

public class CreditSpecification {
    public static Specification<CreditEntity> hasStatut(String statut) {
        return (Root<CreditEntity> root, CriteriaQuery<?> query, CriteriaBuilder cb) ->
                statut != null ? cb.equal(root.get("statut"), statut) : null;
    }

    public static Specification<CreditEntity> hasType(String type) {
        return (Root<CreditEntity> root, CriteriaQuery<?> query, CriteriaBuilder cb) ->
                type != null ? cb.equal(root.get("type"), type) : null;
    }

    public static Specification<CreditEntity> hasDateCreationBetween(String startDate, String endDate) {
        return (Root<CreditEntity> root, CriteriaQuery<?> query, CriteriaBuilder cb) -> {
            if (startDate != null && endDate != null) {
                return cb.between(root.get("date_creation"), startDate, endDate);
            } else if (startDate != null) {
                return cb.greaterThanOrEqualTo(root.get("date_creation"), startDate);
            } else if (endDate != null) {
                return cb.lessThanOrEqualTo(root.get("date_creation"), endDate);
            }
            return null;
        };
    }

    public static Specification<CreditEntity> hasMontantComplet(Double montantComplet) {
        return (Root<CreditEntity> root, CriteriaQuery<?> query, CriteriaBuilder cb) ->
                montantComplet != null ? cb.equal(root.get("montant_complet"), montantComplet) : null;
    }

}
