package com.example.formation.controllers;

import com.example.formation.dto.EtudiantRequestDto;
import com.example.formation.dto.EtudiantResponseDto;
import com.example.formation.dto.InscriptionEtudiantDto;
import com.example.formation.dto.PresenceParEtudiantDto;
import com.example.formation.services.fascade.EtudiantService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/etudiants")
public class    EtudiantController {

    @Autowired
    private EtudiantService etudiantService;

<<<<<<< Updated upstream
    @GetMapping("")
    public ResponseEntity<List<EtudiantResponseDto>> getEtudiants() {
        List<EtudiantResponseDto> etudiants = etudiantService.findAll();
        return new ResponseEntity<>(etudiants, HttpStatus.OK);
    }

    @PostMapping("")
    public ResponseEntity<EtudiantResponseDto> save(@RequestBody EtudiantRequestDto etudiantRequestDto) {
=======
    @GetMapping("/search")
    public Page<EtudiantResponseDto> searchEtudiants(
            @RequestParam(defaultValue = "") String nom,
            @RequestParam(defaultValue = "") String prenom,
            @RequestParam(defaultValue = "") String statut,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy // Nouveau paramètre pour le tri
    ) {
        return etudiantService.findAll(page, size, nom, prenom, statut, sortBy);
    }



    @PostMapping("/etudiants")
    public ResponseEntity<EtudiantResponseDto> save(@Valid @RequestBody EtudiantRequestDto etudiantRequestDto) {
>>>>>>> Stashed changes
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

<<<<<<< Updated upstream
    @PutMapping("/{id}")
    public ResponseEntity<EtudiantResponseDto> update(@RequestBody EtudiantRequestDto etudiantRequestDto, @PathVariable Long id) {
=======
    @PutMapping("/etudiants/{id}")
    public ResponseEntity<EtudiantResponseDto> update(@Valid @RequestBody EtudiantRequestDto etudiantRequestDto, @PathVariable Long id) {
>>>>>>> Stashed changes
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
}
