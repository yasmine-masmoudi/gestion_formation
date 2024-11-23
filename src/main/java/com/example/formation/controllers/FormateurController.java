package com.example.formation.controllers;

import com.example.formation.dto.FormateurRequestDto;
import com.example.formation.dto.FormateurResponseDto;
import com.example.formation.models.FormateurEntity;
import com.example.formation.services.fascade.FormateurService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/formateurs")
public class FormateurController {
    @Autowired
    FormateurService formateurService;

    // POST: Créer un nouvel formateur
    @PostMapping("/add")
    public ResponseEntity<FormateurResponseDto> createFormateur(@RequestBody FormateurRequestDto dto) {
        FormateurResponseDto formateurResponseDto = formateurService.createFormateur(dto);
        return new ResponseEntity<>(formateurResponseDto, HttpStatus.CREATED);
    }
    // Mettre à jour un formateur
    @PutMapping("/update/{id}")
    public ResponseEntity<FormateurResponseDto> updateFormateur(@PathVariable Long id, @RequestBody FormateurRequestDto dto) {
        FormateurResponseDto updatedFormateur = formateurService.updateFormateur(id, dto);
        return ResponseEntity.ok(updatedFormateur);
    }

    // Archiver un formateur
    @PatchMapping("/archive/{id}")
    public ResponseEntity<FormateurResponseDto> archiveFormateur(@PathVariable Long id) {
        // Appeler le service pour archiver le formateur
        FormateurResponseDto archivedFormateur = formateurService.archiveFormateur(id);

        // Retourner la réponse avec un statut OK
        return ResponseEntity.ok(archivedFormateur);
    }

    // Récupérer un formateur par ID
    @GetMapping("/{id}")
    public ResponseEntity<FormateurResponseDto> getFormateurById(@PathVariable Long id) {
        FormateurResponseDto formateur = formateurService.getFormateurById(id);
        return ResponseEntity.ok(formateur);
    }

    // Récupérer tous les formateurs
    @GetMapping("/all")
    public ResponseEntity<Page<FormateurResponseDto>> getAllFormateurs(Pageable pageable) {
        Page<FormateurResponseDto> formateurs = formateurService.getAllFormateurs(pageable);
        return ResponseEntity.ok(formateurs);
    }

    // Récupérer tous les formateurs archivés
    @GetMapping("/archived")
    public ResponseEntity<Page<FormateurResponseDto>> getArchivedFormateurs(Pageable pageable) {
        Page<FormateurResponseDto> archivedFormateurs = formateurService.getArchivedFormateurs(pageable);
        return ResponseEntity.ok(archivedFormateurs);
    }

    // Supprimer un formateur (possibilité de suppression logique)
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteFormateur(@PathVariable Long id) {
        formateurService.deleteArchivedFormateur(id);
        return ResponseEntity.noContent().build();
    }
    @GetMapping("/filter")
    public ResponseEntity<Page<FormateurResponseDto>> filterFormateurs(
            @RequestParam(required = false) String nom,
            @RequestParam(required = false) String prenom,
            @RequestParam(required = false) String numTel,
            @RequestParam(required = false) String email,
            @RequestParam(required = false) String specialite,
            @RequestParam(required = false) String statut,
            @RequestParam(required = false) String cin,
            Pageable pageable) {

        Page<FormateurResponseDto> result = formateurService.filterFormateurs(nom, prenom, numTel, email, specialite, statut, cin,pageable);
        return ResponseEntity.ok(result);
    }


}
