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
public class SeanceEntity implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(nullable = false)
    private Date debut_seance;

    @Column(nullable = false)
    private Date fin_seance;

    @Column(nullable = false)
    private boolean realisee;

    @Column(nullable = false)
    private double som_depenses;

    @Column(nullable = false)
    private String statut;

    @Column(nullable = false)
    private Date date_creation;

    @Column(nullable = false)
    private Date date_modification;

    @Column(nullable = false)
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
