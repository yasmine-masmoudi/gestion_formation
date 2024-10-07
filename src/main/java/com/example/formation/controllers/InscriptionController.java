package com.example.formation.controllers;

import com.example.formation.dto.*;
import com.example.formation.services.fascade.InscriptionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import java.util.List;

@RestController
@RequestMapping("/api/inscriptions")
@Validated
public class InscriptionController {

    private final InscriptionService inscriptionService;

    @Autowired
    public InscriptionController(InscriptionService inscriptionService) {
        this.inscriptionService = inscriptionService;
    }

    @PostMapping
    public ResponseEntity<InscriptionInstanceDto> createInscription(@Valid @RequestBody InscriptionRequestDto inscriptionRequestDto) {
        InscriptionInstanceDto createdInscription = inscriptionService.save(inscriptionRequestDto);
        return new ResponseEntity<>(createdInscription, HttpStatus.CREATED);
    }

    @PutMapping("/{instFormationId}/{etudiantId}")
    public ResponseEntity<InscriptionInstanceDto> updateInscription(
            @Valid @RequestBody InscriptionRequestDto inscriptionRequestDto,
            @PathVariable Long instFormationId,
            @PathVariable Long etudiantId) {
        InscriptionInstanceDto updatedInscription = inscriptionService.update(inscriptionRequestDto, instFormationId, etudiantId);
        return ResponseEntity.ok(updatedInscription);
    }

//    @PatchMapping("/archiver/{instFormationId}/{etudiantId}")
//    public ResponseEntity<Void> archiveInscription(@PathVariable Long instFormationId, @PathVariable Long etudiantId) {
//        inscriptionService.archiverInscription(instFormationId, etudiantId);
//        return ResponseEntity.noContent().build();
//    }

    @GetMapping
    public ResponseEntity<Page<InscriptionEtudiantDto>> getAllInscriptions(
            @PageableDefault(size = 20) Pageable pageable) {
        Page<InscriptionEtudiantDto> inscriptionsPage = inscriptionService.findAll(pageable);
        return ResponseEntity.ok(inscriptionsPage);
    }

    @GetMapping("/{instFormationId}/{etudiantId}")
    public ResponseEntity<InscriptionEtudiantDto> getInscriptionById(
            @PathVariable Long instFormationId, @PathVariable Long etudiantId) {
        InscriptionEtudiantDto inscriptionDto = inscriptionService.findById(instFormationId, etudiantId);
        return ResponseEntity.ok(inscriptionDto);
    }

    @DeleteMapping("/{instFormationId}/{etudiantId}")
    public ResponseEntity<Void> deleteInscription(
            @PathVariable Long instFormationId, @PathVariable Long etudiantId) {
        inscriptionService.deleteInscription(instFormationId, etudiantId);
        return ResponseEntity.noContent().build();
    }

//    @GetMapping("/archivées")
//    public ResponseEntity<List<InscriptionEtudiantDto>> getArchivedInscriptions() {
//        List<InscriptionEtudiantDto> archivedInscriptions = inscriptionService.afficherListeInscriArchivees();
//        return ResponseEntity.ok(archivedInscriptions);
//    }

    @GetMapping("/etudiant/{etudiantId}")
    public ResponseEntity<List<InscriptionEtudiantDto>> getInscriptionsByEtudiant(
            @PathVariable Long etudiantId) {
        List<InscriptionEtudiantDto> inscriptions = inscriptionService.findByEtudiant(etudiantId);
        return ResponseEntity.ok(inscriptions);
    }

    @GetMapping("/tranches/{instFormationId}/{etudiantId}")
    public ResponseEntity<List<TrancheResponseDto>> getTranches(
            @PathVariable Long instFormationId, @PathVariable Long etudiantId) {
        List<TrancheResponseDto> tranches = inscriptionService.getTranches(instFormationId, etudiantId);
        return ResponseEntity.ok(tranches);
    }

    @GetMapping("/filtrer")
    public ResponseEntity<Page<InscriptionEtudiantDto>> filterInscriptions(
            @RequestParam(required = false) String statut,
            @RequestParam(required = false) String startDate,
            @RequestParam(required = false) String endDate,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        Page<InscriptionEtudiantDto> filteredInscriptions = inscriptionService.findByFilters(statut, startDate, endDate, page, size);
        return ResponseEntity.ok(filteredInscriptions);
    }
}
