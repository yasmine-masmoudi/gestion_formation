package com.example.formation.controllers;

import com.example.formation.dto.FormationRequestDto;
import com.example.formation.dto.FormationResponseDTO;
import com.example.formation.services.fascade.FormationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/api/formations")
public class FormationController {

    private  FormationService formationService;

    public FormationController(FormationService formationService) {
        this.formationService = formationService;
    }

    @PostMapping
    public ResponseEntity<FormationResponseDTO> createFormation(@RequestBody FormationRequestDto formationRequestDto) {
        FormationResponseDTO savedFormation = formationService.saveFormation(formationRequestDto);
        return ResponseEntity.ok(savedFormation);
    }

    @GetMapping("/{id}")
    public ResponseEntity<FormationResponseDTO> getFormationById(@PathVariable Long id) {
        FormationResponseDTO formation = formationService.findById(id);
        return ResponseEntity.ok(formation);
    }

    /*@GetMapping("/date-archivage/{date}")
    public ResponseEntity<List<FormationResponseDTO>> getFormationsByDateArchivage(@PathVariable Date date) {
        List<FormationResponseDTO> formations = formationService.findBydate_archivage(date);
        return ResponseEntity.ok(formations);
    }*/

    @GetMapping
    public ResponseEntity<List<FormationResponseDTO>> getAllFormations() {
        List<FormationResponseDTO> formations = formationService.getAllFormations();
        return ResponseEntity.ok(formations);
    }

    @GetMapping("/titre/{titre}")
    public ResponseEntity<List<FormationResponseDTO>> getFormationsByTitre(@PathVariable String titre) {
        List<FormationResponseDTO> formations = formationService.findbytitre(titre);
        return ResponseEntity.ok(formations);
    }

    @GetMapping("/niveau/{niveau}")
    public ResponseEntity<List<FormationResponseDTO>> getFormationsByNiveau(@PathVariable String niveau) {
        List<FormationResponseDTO> formations = formationService.findbyniveau(niveau);
        return ResponseEntity.ok(formations);
    }

    @PutMapping("/{id}")
    public ResponseEntity<FormationResponseDTO> updateFormation(
            @PathVariable Long id,
            @RequestBody FormationRequestDto formationRequestDto) {
        FormationResponseDTO updatedFormation = formationService.updateFormation(formationRequestDto, id);
        return ResponseEntity.ok(updatedFormation);
    }

    @PutMapping("/archiver/{id}")
    public ResponseEntity<FormationResponseDTO> archiverFormation(@PathVariable Long id) {
        FormationResponseDTO archivedFormation = formationService.archiverFormation(id);
        return ResponseEntity.ok(archivedFormation);
    }
}
