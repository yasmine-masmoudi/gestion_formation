package com.example.formation.controllers;

import com.example.formation.dto.EtudiantRequestDto;
import com.example.formation.dto.EtudiantResponseDto;
import com.example.formation.dto.InscriptionEtudiantDto;
import com.example.formation.dto.PresenceParEtudiantDto;
import com.example.formation.services.fascade.EtudiantService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/etudiants")
@Validated // Add this to enable method-level validation
public class EtudiantController {

    @Autowired
    private EtudiantService etudiantService;

    @GetMapping
    public ResponseEntity<Page<EtudiantResponseDto>> getAllEtudiants(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String nom,
            @RequestParam(required = false) String prenom,
            @RequestParam(required = false) String statut,
            @RequestParam(defaultValue = "id") String sortBy) {

        Page<EtudiantResponseDto> etudiants = etudiantService.findAll(page, size, nom, prenom, statut, sortBy);
        return new ResponseEntity<>(etudiants, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<EtudiantResponseDto> save(@Valid @RequestBody EtudiantRequestDto etudiantRequestDto) {
        EtudiantResponseDto etudiantResponseDto = etudiantService.save(etudiantRequestDto);
        return new ResponseEntity<>(etudiantResponseDto, HttpStatus.CREATED);
    }

    @DeleteMapping("/id/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        etudiantService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/archiver/{id}")
    public ResponseEntity<EtudiantResponseDto> archiverEtudiant(@PathVariable Long id) {
        EtudiantResponseDto etudiantResponseDto = etudiantService.archiverEtudiant(id);
        return ResponseEntity.ok(etudiantResponseDto);
    }

    @PutMapping("/{id}")
    public ResponseEntity<EtudiantResponseDto> update(@Valid @RequestBody EtudiantRequestDto etudiantRequestDto, @PathVariable Long id) {
        EtudiantResponseDto etudiantResponseDto = etudiantService.update(etudiantRequestDto, id);
        return ResponseEntity.accepted().body(etudiantResponseDto);
    }

    @GetMapping("/id/{id_etudiant}")
    public ResponseEntity<EtudiantResponseDto> findById(@PathVariable("id_etudiant") Long id) {
        EtudiantResponseDto etudiantResponseDto = etudiantService.findById(id);
        return ResponseEntity.ok(etudiantResponseDto);
    }

    @GetMapping("/{id}/inscriptions")
    public ResponseEntity<List<InscriptionEtudiantDto>> getInscriptions(@PathVariable Long id) {
        List<InscriptionEtudiantDto> inscriptions = etudiantService.getInscriptions(id);
        return ResponseEntity.ok(inscriptions);
    }

    @GetMapping("/{id}/presences")
    public ResponseEntity<List<PresenceParEtudiantDto>> getPresences(@PathVariable Long id) {
        List<PresenceParEtudiantDto> presences = etudiantService.getPresencesEtudiant(id);
        return ResponseEntity.ok(presences);
    }

    @GetMapping("/search")
    public ResponseEntity<Page<EtudiantResponseDto>> searchEtudiants(
            @RequestParam String query,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Page<EtudiantResponseDto> etudiants = etudiantService.searchByNomOrPrenom(query, page, size);
        return ResponseEntity.ok(etudiants);
    }

    @GetMapping("/phone")
    public ResponseEntity<List<EtudiantResponseDto>> getEtudiantsByNumTel(@RequestParam String numTel) {
        List<EtudiantResponseDto> etudiants = etudiantService.findByNumTel(numTel);
        return ResponseEntity.ok(etudiants);
    }
}
