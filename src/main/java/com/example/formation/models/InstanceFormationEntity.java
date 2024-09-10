package com.example.formation.models;

import com.example.formation.listeners.InstanceFormationListener;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table
@Data
@AllArgsConstructor
@NoArgsConstructor
@EntityListeners(InstanceFormationListener.class)  // Lien avec le listener
public class InstanceFormationEntity {

    @Id
    @GeneratedValue(strategy= GenerationType.AUTO)
    private Long id;

    @Column
    private double prix;

    @Column
    private int nbre_heures;

    @Column
    private double som_depenses;

    @Column
    private String debut;

    @Column
    private  String fin;

    @Column
    private String statut="actif";

    @Column
    private String date_creation;

    @Column
    private String date_modification;

    @Column
    private String date_archivage;

    @OneToMany(mappedBy = "instanceFormation",fetch = FetchType.EAGER,cascade = CascadeType.ALL)
    private List<EnseignementEntity> enseignements;

    @OneToMany(mappedBy = "instanceFormation",fetch = FetchType.EAGER,cascade = CascadeType.ALL)
    private List<InscriptionEntity> inscriptions;

    @ManyToOne
    private FormationEntity formation;

    @ManyToOne
    private SessionEntity session;

    @OneToMany(mappedBy = "instanceFormation",fetch = FetchType.LAZY,cascade = CascadeType.ALL)
    private List<SeanceEntity> seances;



}
