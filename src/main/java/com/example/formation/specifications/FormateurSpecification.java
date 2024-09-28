package com.example.formation.specifications;

import com.example.formation.models.FormateurEntity;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import org.springframework.data.jpa.domain.Specification;

public class FormateurSpecification {
    public static Specification<FormateurEntity> hasNom(String nom) {
        return (Root<FormateurEntity> root, CriteriaQuery<?> query, CriteriaBuilder cb) ->
                cb.like(root.get("nom"), "%" + nom + "%");
    }

    public static Specification<FormateurEntity> hasPrenom(String prenom) {
        return (Root<FormateurEntity> root, CriteriaQuery<?> query, CriteriaBuilder cb) ->
                cb.like(root.get("prenom"), "%" + prenom + "%");
    }

    public static Specification<FormateurEntity> hasNumTel(String numTel) {
        return (Root<FormateurEntity> root, CriteriaQuery<?> query, CriteriaBuilder cb) ->
                cb.equal(root.get("num_tel"), numTel);
    }

    public static Specification<FormateurEntity> hasEmail(String email) {
        return (Root<FormateurEntity> root, CriteriaQuery<?> query, CriteriaBuilder cb) ->
                cb.like(root.get("email"), "%" + email + "%");
    }

    public static Specification<FormateurEntity> hasSpecialite(String specialite) {
        return (Root<FormateurEntity> root, CriteriaQuery<?> query, CriteriaBuilder cb) ->
                cb.like(root.get("specialité"), "%" + specialite + "%");
    }

    public static Specification<FormateurEntity> hasStatut(String statut) {
        return (Root<FormateurEntity> root, CriteriaQuery<?> query, CriteriaBuilder cb) ->
                cb.equal(root.get("statut"), statut);
    }
    public static Specification<FormateurEntity> hasCin(String cin) {
        return (Root<FormateurEntity> root, CriteriaQuery<?> query, CriteriaBuilder cb) ->
                cb.equal(root.get("cin"), cin);
    }
}
