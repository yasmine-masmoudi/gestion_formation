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
public class EtudiantEntity implements Serializable {

    @Id
    @GeneratedValue(strategy= GenerationType.AUTO)
    private Long id;

    @Column(nullable = false)
    private String nom;

    @Column(nullable = false)
    private  String prenom;

    @Column(nullable = false)
    private int num_tel;

    @Column(nullable = false)
    private  String email;

    @Column(nullable = false)
    private String statut;

    @Column(nullable = false)
    private Date date_creation;

    @Column(nullable = false)
    private Date date_modification;

    @Column(nullable = false)
    private Date date_archivage;

    @OneToMany(mappedBy = "etudiant",fetch = FetchType.EAGER,cascade = CascadeType.ALL)
    private List<PresenceEtudiantEntity> presencesEtudiants;
    @OneToMany(mappedBy = "etudiant",fetch = FetchType.EAGER,cascade = CascadeType.ALL)
   private List<InscriptionEntity> inscriptions;
}
