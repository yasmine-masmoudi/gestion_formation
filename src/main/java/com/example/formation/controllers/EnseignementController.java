package com.example.formation.controllers;

import com.example.formation.dto.EnseignementRequestDto;
import com.example.formation.dto.EnseignementResponseDto;
import com.example.formation.services.fascade.EnseignementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/enseignements")
public class EnseignementController {

    @Autowired
    private EnseignementService enseignementService;

    // Ajouter un enseignement
    @PostMapping("/add")
    public ResponseEntity<EnseignementResponseDto> createEnseignement(@RequestBody EnseignementRequestDto dto) {
        EnseignementResponseDto createdEnseignement = enseignementService.createEnseignement(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdEnseignement);
    }

    // Modifier un enseignement
    @PutMapping("/update/{id}")
    public ResponseEntity<EnseignementResponseDto> updateEnseignement(@PathVariable Long id, @RequestBody EnseignementRequestDto dto) {
        EnseignementResponseDto updatedEnseignement = enseignementService.updateEnseignement(id, dto);
        return ResponseEntity.ok(updatedEnseignement);
    }

    // Archiver un enseignement
    @PatchMapping("/archive/{id}")
    public ResponseEntity<EnseignementResponseDto> archiveEnseignement(@PathVariable Long id) {
        EnseignementResponseDto archivedEnseignement = enseignementService.archiveEnseignement(id);
        return ResponseEntity.ok(archivedEnseignement);
    }

    // Récupérer un enseignement par ID
    @GetMapping("/{id}")
    public ResponseEntity<EnseignementResponseDto> getEnseignementById(@PathVariable Long id) {
        EnseignementResponseDto enseignement = enseignementService.getEnseignementById(id);
        return ResponseEntity.ok(enseignement);
    }

    // Récupérer tous les enseignements
    @GetMapping("/all")
    public ResponseEntity<List<EnseignementResponseDto>> getAllEnseignements() {
        List<EnseignementResponseDto> enseignements = enseignementService.getAllEnseignements();
        return ResponseEntity.ok(enseignements);
    }

    // Récupérer les enseignements archivés
    @GetMapping("/archived")
    public ResponseEntity<List<EnseignementResponseDto>> getArchivedEnseignements() {
        List<EnseignementResponseDto> archivedEnseignements = enseignementService.getArchivedEnseignements();
        return ResponseEntity.ok(archivedEnseignements);
    }

    // Supprimer un enseignement
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteEnseignement(@PathVariable Long id) {
        enseignementService.deleteEnseignement(id);
        return ResponseEntity.noContent().build();
    }
}

