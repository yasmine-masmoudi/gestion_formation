package com.example.formation.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.sql.Date;
import java.util.List;

@Entity
@Table
@Data
@AllArgsConstructor
@NoArgsConstructor
public class SeanceEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column
    private String title;

    @Column
    private String date_seance;

    @Column
    private String start;

    @Column
    private String end;

    @Column
    private boolean realisee;

    @Column
    private double som_depenses;

    @Column
    private String statut;

    @Column
    private String date_creation;

    @Column
    private String date_modification;

    @Column
    private String date_archivage;

    @OneToMany(mappedBy = "seance",fetch = FetchType.LAZY,cascade = CascadeType.ALL)
    private List<PresenceEtudiantEntity> presencesEtudiants;

    @ManyToOne
    private FormateurEntity formateur;

    @ManyToOne
    private InstanceFormationEntity instanceFormation;

    @ManyToOne
    private SalleEntity salle;


}
