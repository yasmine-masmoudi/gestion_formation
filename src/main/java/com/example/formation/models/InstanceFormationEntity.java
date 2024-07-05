package com.example.formation.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

@Entity
@Table
@Data
@AllArgsConstructor
@NoArgsConstructor
public class InstanceFormationEntity implements Serializable {

    @Id
    @GeneratedValue(strategy= GenerationType.AUTO)
    private Long id;

    @Column(nullable = false)
    private double prix;

    @Column(nullable = false)
    private int nbre_heures;

    @Column(nullable = false)
    private int session;

    @Column(nullable = false)
    private double som_depenses;

    @Column(nullable = false)
    private Date debut;

    @Column(nullable = false)
    private  Date fin;

    @Column(nullable = false)
    private String statut;

    @Column(nullable = false)
    private Date date_creation;

    @Column(nullable = false)
    private Date date_modification;

    @Column(nullable = false)
    private Date date_archivage;

    @OneToMany(mappedBy = "instanceFormation",fetch = FetchType.EAGER,cascade = CascadeType.ALL)
    private List<EnseignementEntity> enseignements;

    @OneToMany(mappedBy = "instanceFormation",fetch = FetchType.EAGER,cascade = CascadeType.ALL)
    private List<InscriptionEntity> inscriptions;

    @ManyToOne
    private FormationEntity formation;

    @OneToMany(mappedBy = "instanceFormation",fetch = FetchType.LAZY,cascade = CascadeType.ALL)
    private List<SeanceEntity> seances;


}
