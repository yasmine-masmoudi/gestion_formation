package com.example.formation.models;

import jakarta.persistence.*;
import lombok.ToString;

import java.io.Serializable;
import java.util.List;

@Entity
@Table
@ToString
public class EnseignementEntity implements Serializable {

    @EmbeddedId
    private EnseignementKey id;



    @ManyToOne
    @MapsId("inst_formation_id")
    @JoinColumn(name = "inst_formation_id")
    private  InstanceFormationEntity instanceFormation;

    @ManyToOne()
    @MapsId("formateur_id")
    @JoinColumn(name = "formateur_id")
    private FormateurEntity formateur;

    @ManyToOne()
    @MapsId("matiere_id")
    @JoinColumn(name = "matiere_id")
    private MatiereEntity matiere;


    @Column(nullable = false)
    private int nbre_heures;

    @Column(nullable = false)
    private double prix_heures;

    @OneToMany(mappedBy = "enseignement",fetch = FetchType.EAGER,cascade = CascadeType.ALL)
    private List<CreditEntity> credits;


}
