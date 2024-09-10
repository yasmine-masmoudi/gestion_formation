package com.example.formation.models;

import com.example.formation.listeners.TrancheEntityListener;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.sql.Date;

@Entity
@Table
@Data
@AllArgsConstructor
@NoArgsConstructor
@EntityListeners(TrancheEntityListener.class)
public class TrancheEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column
    private double valeur;

    @Column
    private String type;

    @Column
    private String date;

    @Column
    private String statut="actif";

    @Column
    private String date_creation;

    @Column
    private String date_modification;

    @Column
    private String date_archivage;

    @ManyToOne
    private InscriptionEntity inscription;

}
