package com.example.formation.controllers;

import com.example.formation.dto.FormationRequestDto;
import com.example.formation.dto.FormationResponseDTO;
import com.example.formation.services.fascade.FormationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/formations")
public class FormationController {

    @Autowired
    private FormationService formationService;

    @PostMapping
    public ResponseEntity<FormationResponseDTO> saveFormation(@RequestBody FormationRequestDto formationRequestDto) {
        FormationResponseDTO response = formationService.saveFormation(formationRequestDto);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<FormationResponseDTO> findById(@PathVariable Long id) {
        FormationResponseDTO response = formationService.findById(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/date/{date}")
    public ResponseEntity<List<FormationResponseDTO>> findByDateArchivage(@PathVariable String date) {
        List<FormationResponseDTO> response = formationService.findBydate_archivage(date);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/titre/{titre}")
    public ResponseEntity<List<FormationResponseDTO>> findByTitre(@PathVariable String titre) {
        List<FormationResponseDTO> response = formationService.findbytitre(titre);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/niveau/{niveau}")
    public ResponseEntity<List<FormationResponseDTO>> findByNiveau(@PathVariable String niveau) {
        List<FormationResponseDTO> response = formationService.findbyniveau(niveau);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<FormationResponseDTO> updateFormation(@RequestBody FormationRequestDto formationRequestDto, @PathVariable Long id) {
        FormationResponseDTO response = formationService.updateFormation(formationRequestDto, id);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFormation(@PathVariable Long id) {
        formationService.deleteFormation(id);
        return ResponseEntity.noContent().build();
    }
}

