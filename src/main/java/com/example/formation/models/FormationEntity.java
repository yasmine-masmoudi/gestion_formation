package com.example.formation.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;

@Entity
@Table
@Data
@AllArgsConstructor
@NoArgsConstructor
public class FormationEntity {
    @Id
    @GeneratedValue(strategy= GenerationType.AUTO)
    private Long id;

    @Column(nullable = false)
    private String titre;

    @Column
    private String niveau;

    private  String description;

    @Column
    private String statut;

    @Column
    private String date_creation;

    @Column
    private String date_modification;

    @Column
    private Date date_archivage;

    @OneToMany(mappedBy = "formation",fetch = FetchType.LAZY,cascade = CascadeType.ALL)
    private List<InstanceFormationEntity> instancesFormation;

    @ManyToMany
    @JoinTable(name="formation-matiere",joinColumns = @JoinColumn(name = "formationId"),
            inverseJoinColumns = @JoinColumn(name = "matiereId"))
    private List<MatiereEntity> matieres;


     {
    }


}
