package com.example.formation.specifications;

import com.example.formation.models.EtudiantEntity;
import org.springframework.data.jpa.domain.Specification;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;

public class EtudiantSpecification {

    public static Specification<EtudiantEntity> hasNom(String nom) {
        return (Root<EtudiantEntity> root, CriteriaQuery<?> query, CriteriaBuilder cb) ->
                cb.like(root.get("nom"), "%" + nom + "%");
    }

    public static Specification<EtudiantEntity> hasPrenom(String prenom) {
        return (Root<EtudiantEntity> root, CriteriaQuery<?> query, CriteriaBuilder cb) ->
                cb.like(root.get("prenom"), "%" + prenom + "%");
    }

    public static Specification<EtudiantEntity> hasStatut(String statut) {
        return (Root<EtudiantEntity> root, CriteriaQuery<?> query, CriteriaBuilder cb) ->
                cb.equal(root.get("statut"), statut);
    }
}
