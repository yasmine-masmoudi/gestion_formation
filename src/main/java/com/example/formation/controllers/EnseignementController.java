package com.example.formation.controllers;

import com.example.formation.dto.EnseignementFormateurDto;
import com.example.formation.dto.EnseignementInstanceDto;
import com.example.formation.dto.EnseignementRequestDto;
import com.example.formation.models.EnseignementKey;
import com.example.formation.services.fascade.EnseignementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/enseignements")
public class EnseignementController {

    @Autowired
    private EnseignementService enseignementService;

    // Créer un enseignement
    @PostMapping
    public ResponseEntity<EnseignementInstanceDto> createEnseignement(@RequestBody EnseignementRequestDto enseignementRequestDto) {
        EnseignementInstanceDto newEnseignement = enseignementService.createEnseignement(enseignementRequestDto);
        return new ResponseEntity<>(newEnseignement, HttpStatus.CREATED);
    }

    // Mettre à jour un enseignement
    @PutMapping("/{instanceFormationId}/{formateurId}/{matiereId}")
    public ResponseEntity<EnseignementInstanceDto> updateEnseignement(
            @PathVariable Long instanceFormationId,
            @PathVariable Long formateurId,
            @PathVariable Long matiereId,
            @RequestBody EnseignementRequestDto enseignementRequestDto) {

        EnseignementKey enseignementKey = new EnseignementKey();
        enseignementKey.setInst_formation_id(instanceFormationId);
        enseignementKey.setFormateur_id(formateurId);
        enseignementKey.setMatiere_id(matiereId);

        EnseignementInstanceDto updatedEnseignement = enseignementService.updateEnseignement(enseignementKey, enseignementRequestDto);
        return new ResponseEntity<>(updatedEnseignement, HttpStatus.OK);
    }

    // Archiver un enseignement
    @PatchMapping("/archive/{instanceFormationId}/{formateurId}/{matiereId}")
    public ResponseEntity<Void> archiveEnseignement(
            @PathVariable Long instanceFormationId,
            @PathVariable Long formateurId,
            @PathVariable Long matiereId) {

        EnseignementKey enseignementKey = new EnseignementKey();
        enseignementKey.setInst_formation_id(instanceFormationId);
        enseignementKey.setFormateur_id(formateurId);
        enseignementKey.setMatiere_id(matiereId);

        enseignementService.archiveEnseignement(enseignementKey);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    // Supprimer un enseignement
    @DeleteMapping("/{instanceFormationId}/{formateurId}/{matiereId}")
    public ResponseEntity<Void> deleteEnseignement(
            @PathVariable Long instanceFormationId,
            @PathVariable Long formateurId,
            @PathVariable Long matiereId) {

        EnseignementKey enseignementKey = new EnseignementKey();
        enseignementKey.setInst_formation_id(instanceFormationId);
        enseignementKey.setFormateur_id(formateurId);
        enseignementKey.setMatiere_id(matiereId);

        enseignementService.deleteEnseignement(enseignementKey);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    // Récupérer tous les enseignements
    @GetMapping
    public ResponseEntity<List<EnseignementFormateurDto>> findAllEnseignements() {
        List<EnseignementFormateurDto> enseignements = enseignementService.findAllEnseignement();
        return new ResponseEntity<>(enseignements, HttpStatus.OK);
    }

    // Récupérer un enseignement par ID (composé)
    @GetMapping("/{instanceFormationId}/{formateurId}/{matiereId}")
    public ResponseEntity<EnseignementFormateurDto> findEnseignementById(
            @PathVariable Long instanceFormationId,
            @PathVariable Long formateurId,
            @PathVariable Long matiereId) {

        EnseignementKey enseignementKey = new EnseignementKey();
        enseignementKey.setInst_formation_id(instanceFormationId);
        enseignementKey.setFormateur_id(formateurId);
        enseignementKey.setMatiere_id(matiereId);

        EnseignementFormateurDto enseignement = enseignementService.findById(enseignementKey);
        return new ResponseEntity<>(enseignement, HttpStatus.OK);
    }

    // Récupérer les enseignements archivés
    @GetMapping("/archived")
    public ResponseEntity<List<EnseignementFormateurDto>> getArchivedEnseignements() {
        List<EnseignementFormateurDto> archivedEnseignements = enseignementService.getArchivedEnseignements();
        return new ResponseEntity<>(archivedEnseignements, HttpStatus.OK);
    }

    // Récupérer les enseignements par formateur
    @GetMapping("/formateur/{formateurId}")
    public ResponseEntity<List<EnseignementFormateurDto>> findByFormateurId(@PathVariable Long formateurId) {
        List<EnseignementFormateurDto> enseignements = enseignementService.findByIdFormateur(formateurId);
        return new ResponseEntity<>(enseignements, HttpStatus.OK);
    }

    @GetMapping("/filter")
    public ResponseEntity<List<EnseignementFormateurDto>> filterEnseignements(
            @RequestParam(required = false) String statut,
            @RequestParam(required = false) String startDate,
            @RequestParam(required = false) String endDate) {
        List<EnseignementFormateurDto> result = enseignementService.filterEnseignements(statut, startDate, endDate);
        return ResponseEntity.ok(result);
    }
}