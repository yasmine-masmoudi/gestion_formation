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
public class CreditEntity implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(nullable = false)
    private double montant_complé;

    @Column(nullable = false)
    private String type;

    @Column(nullable = false)
    private String statut;

    @Column(nullable = false)
    private double avance;

    @Column(nullable = false)
    private Date date_creation;

    @Column(nullable = false)
    private Date date_modification;

    @Column(nullable = false)
    private Date date_archivage;

    @ManyToOne
    private EnseignementEntity enseignement;
}
