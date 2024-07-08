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
public class InstanceFormationEntity {

    @Id
    @GeneratedValue(strategy= GenerationType.AUTO)
    private Long id;

    @Column
    private double prix;

    @Column
    private int nbre_heures;

    @Column
    private int session;

    @Column
    private double som_depenses;

    @Column
    private Date debut;

    @Column
    private  Date fin;

    @Column
    private String statut;

    @Column
    private Date date_creation;

    @Column
    private Date date_modification;

    @Column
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
