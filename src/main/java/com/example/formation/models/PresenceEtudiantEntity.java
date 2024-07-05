package com.example.formation.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
@Entity
@Table
@Data
@AllArgsConstructor
@NoArgsConstructor
public class PresenceEtudiantEntity implements Serializable {
    @EmbeddedId
    private PresenceEtudiantKey id;

    @Column(nullable = false)
    private boolean presence;

    @ManyToOne()
    @MapsId("etudiant_id")
    @JoinColumn(name = "etudiant_id")
    private EtudiantEntity etudiant;

    @ManyToOne()
    @MapsId("seance_id")
    @JoinColumn(name = "seance_id")
    private SeanceEntity seance;
}