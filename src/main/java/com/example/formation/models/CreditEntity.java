package com.example.formation.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Date;

@Entity
@Table
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreditEntity{

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column
    private double montant_complet;

    @Column
    private String type;

    @Column
    private String statut="actif";

    @Column
    private double avance;

    @Column
    private Boolean estPaye = false;  // Indicateur de paiement complet

    @Column
    private String date_creation;

    @Column
    private String date_modification;

    @Column
    private String date_archivage;

    @ManyToOne
    private EnseignementEntity enseignement;
}
