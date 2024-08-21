package com.example.formation.controllers;

import com.example.formation.dto.EtudiantRequestDto;
import com.example.formation.dto.EtudiantResponseDto;
import com.example.formation.dto.InscriptionEtudiantDto;
import com.example.formation.dto.PresenceParEtudiantDto;
import com.example.formation.services.fascade.EtudiantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/etudiants")
public class EtudiantController {

    @Autowired
    private EtudiantService etudiantService;

    @GetMapping("")
    public ResponseEntity<List<EtudiantResponseDto>> getEtudiants() {
        List<EtudiantResponseDto> etudiants = etudiantService.findAll();
        return new ResponseEntity<>(etudiants, HttpStatus.OK);
    }

    @PostMapping("")
    public ResponseEntity<EtudiantResponseDto> save(@RequestBody EtudiantRequestDto etudiantRequestDto) {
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
    public ResponseEntity<EtudiantResponseDto> update(@RequestBody EtudiantRequestDto etudiantRequestDto, @PathVariable Long id) {
        EtudiantResponseDto etudiantResponseDto = etudiantService.update(etudiantRequestDto, id);
        return ResponseEntity.accepted().body(etudiantResponseDto);
    }

    @GetMapping("/id/{id_etudiant}")
    public ResponseEntity<EtudiantResponseDto> findById(@PathVariable("id_etudiant") Long id) {
        EtudiantResponseDto etudiantResponseDto = etudiantService.findById(id);
        return ResponseEntity.ok(etudiantResponseDto);
    }


    // Endpoint to get all inscriptions for a student
    @GetMapping("/{id}/inscriptions")
    public List<InscriptionEtudiantDto> getInscriptions(@PathVariable Long id) {
        return etudiantService.getInscriptions(id);
    }

    // Endpoint to get all presences for a student
    @GetMapping("/{id}/presences")
    public List<PresenceParEtudiantDto> getPresencesEtudiant(@PathVariable Long id) {
        return etudiantService.getPresencesEtudiant(id);
    }
}
