package com.example.formation.controllers;

import com.example.formation.dto.*;
import com.example.formation.services.fascade.InscriptionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/inscriptions")
public class InscriptionController {

    private final InscriptionService inscriptionService;

    @Autowired
    public InscriptionController(InscriptionService inscriptionService) {
        this.inscriptionService = inscriptionService;
    }

    @PostMapping
    public ResponseEntity<InscriptionInstanceDto> createInscription(@RequestBody InscriptionRequestDto inscriptionRequestDto) {
        InscriptionInstanceDto responseDto = inscriptionService.save(inscriptionRequestDto);
        return new ResponseEntity<>(responseDto, HttpStatus.CREATED);
    }

    @PutMapping("/{instFormationId}/{etudiantId}")
    public ResponseEntity<InscriptionInstanceDto> updateInscription(
            @RequestBody InscriptionRequestDto inscriptionRequestDto,
            @PathVariable Long instFormationId,
            @PathVariable Long etudiantId) {
        InscriptionInstanceDto responseDto = inscriptionService.update(inscriptionRequestDto, instFormationId, etudiantId);
        return new ResponseEntity<>(responseDto, HttpStatus.OK);
    }

    @PostMapping("/archive/{instFormationId}/{etudiantId}")
    public ResponseEntity<Void> archiveInscription(
            @PathVariable Long instFormationId,
            @PathVariable Long etudiantId,
            @RequestBody String dateArchivage) {
        inscriptionService.archiverInscription(instFormationId, etudiantId);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @GetMapping
    public ResponseEntity<List<InscriptionEtudiantDto>> getAllInscriptions() {
        List<InscriptionEtudiantDto> responseDtos = inscriptionService.findAll();
        return new ResponseEntity<>(responseDtos, HttpStatus.OK);
    }

    @GetMapping("/{instFormationId}/{etudiantId}")
    public ResponseEntity<InscriptionEtudiantDto> getInscriptionById(
            @PathVariable Long instFormationId,
            @PathVariable Long etudiantId) {
        InscriptionEtudiantDto responseDto = inscriptionService.findById(instFormationId, etudiantId);
        return new ResponseEntity<>(responseDto, HttpStatus.OK);
    }

    @DeleteMapping("/{instFormationId}/{etudiantId}")
    public ResponseEntity<Void> deleteInscription(
            @PathVariable Long instFormationId,
            @PathVariable Long etudiantId) {
        inscriptionService.deleteInscription(instFormationId, etudiantId);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @GetMapping("/archivees")
    public ResponseEntity<List<InscriptionEtudiantDto>> getArchivedInscriptions() {
        List<InscriptionEtudiantDto> responseDtos = inscriptionService.afficherListeInscriArchivees();
        return new ResponseEntity<>(responseDtos, HttpStatus.OK);
    }

    @GetMapping("/{instFormationId}/{etudiantId}/tranches")
    public ResponseEntity<List<TrancheResponseDto>> getTranches(
            @PathVariable Long instFormationId,
            @PathVariable Long etudiantId) {
        List<TrancheResponseDto> responseDtos = inscriptionService.getTranches(instFormationId, etudiantId);
        return new ResponseEntity<>(responseDtos, HttpStatus.OK);
    }

    @PostMapping("/check-montant-complet/{instFormationId}/{etudiantId}")
    public ResponseEntity<Void> checkMontantComplet(
            @PathVariable Long instFormationId,
            @PathVariable Long etudiantId) {
        inscriptionService.checkMontantComplet(instFormationId, etudiantId);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @GetMapping("/date-range")
    public ResponseEntity<List<InscriptionEtudiantDto>> getInscriptionsByDateRange(
            @RequestParam String startDate,
            @RequestParam String endDate) {
        List<InscriptionEtudiantDto> responseDtos = inscriptionService.findByDateRange(startDate, endDate);
        return new ResponseEntity<>(responseDtos, HttpStatus.OK);
    }

    @GetMapping("/statut")
    public ResponseEntity<List<InscriptionEtudiantDto>> getInscriptionsByStatut(@RequestParam String statut) {
        List<InscriptionEtudiantDto> responseDtos = inscriptionService.findByStatut(statut);
        return new ResponseEntity<>(responseDtos, HttpStatus.OK);
    }
}
