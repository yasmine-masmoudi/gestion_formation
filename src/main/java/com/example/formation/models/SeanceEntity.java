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
    private Date debut_seance;

    @Column
    private Date fin_seance;

    @Column
    private boolean realisee;

    @Column
    private double som_depenses;

    @Column
    private String statut;

    @Column
    private Date date_creation;

    @Column
    private Date date_modification;

    @Column
    private Date date_archivage;

    @OneToMany(mappedBy = "seance",fetch = FetchType.LAZY,cascade = CascadeType.ALL)
    private List<PresenceEtudiantEntity> presencesEtudiants;

    @ManyToOne
    private FormateurEntity formateur;

    @ManyToOne
    private InstanceFormationEntity instanceFormation;

    @ManyToOne
    private SalleEntity salle;


}
