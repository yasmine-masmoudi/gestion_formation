package com.example.formation.controllers;

import com.example.formation.dto.EtudiantRequestDto;
import com.example.formation.dto.EtudiantResponseDto;
import com.example.formation.dto.InscriptionEtudiantDto;
import com.example.formation.dto.PresenceParEtudiantDto;
import com.example.formation.services.fascade.EtudiantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("")
public class    EtudiantController {

    @Autowired
    private EtudiantService etudiantService;

    @GetMapping("/etudiants")
    public Page<EtudiantResponseDto> getAllEtudiants(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return etudiantService.findAll(page, size);
    }


    @PostMapping("/etudiants")
    public ResponseEntity<EtudiantResponseDto> save(@RequestBody EtudiantRequestDto etudiantRequestDto) {
        EtudiantResponseDto etudiantResponseDto = etudiantService.save(etudiantRequestDto);
        return new ResponseEntity<>(etudiantResponseDto, HttpStatus.CREATED);
    }

    @DeleteMapping("/etudiants/id/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        etudiantService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/etudiants/archiver/{id}")
    public ResponseEntity<EtudiantResponseDto> archiverEtudiant(@PathVariable Long id) {
        EtudiantResponseDto etudiantResponseDto = etudiantService.archiverEtudiant(id);
        return ResponseEntity.ok(etudiantResponseDto);
    }

    @PutMapping("/etudiants/{id}")
    public ResponseEntity<EtudiantResponseDto> update(@RequestBody EtudiantRequestDto etudiantRequestDto, @PathVariable Long id) {
        EtudiantResponseDto etudiantResponseDto = etudiantService.update(etudiantRequestDto, id);
        return ResponseEntity.accepted().body(etudiantResponseDto);
    }

        @GetMapping("/etudiants/id/{id_etudiant}")
    public ResponseEntity<EtudiantResponseDto> findById(@PathVariable("id_etudiant") Long id) {
        EtudiantResponseDto etudiantResponseDto = etudiantService.findById(id);
        return ResponseEntity.ok(etudiantResponseDto);
    }


    @GetMapping("/etudiants/{id}/inscriptions")
    public ResponseEntity<List<InscriptionEtudiantDto>> getInscriptions(@PathVariable Long id) {
        List<InscriptionEtudiantDto> inscriptions = etudiantService.getInscriptions(id);
        return ResponseEntity.ok(inscriptions);
    }

    @GetMapping("/etudiants/{id}/presences")
    public ResponseEntity<List<PresenceParEtudiantDto>> getPresences(@PathVariable Long id) {
        List<PresenceParEtudiantDto> presences = etudiantService.getPresencesEtudiant(id);
        return ResponseEntity.ok(presences);
    }

    @GetMapping("/etudiants/88")
    public Page<EtudiantResponseDto> getEtudiantsByStatut(
            @RequestParam String statut,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return etudiantService.findByStatut(statut, page, size);
    }
//
//    @GetMapping("/etudiants/created-after")
//    public Page<EtudiantResponseDto> getEtudiantsByDateCreation(
//            @RequestParam String date_creation,
//            @RequestParam(defaultValue = "0") int page,
//            @RequestParam(defaultValue = "10") int size) {
//        return etudiantService.findByDateCreationAfter(date_creation, page, size);
//    }

    @GetMapping("/etudiants/search")
    public Page<EtudiantResponseDto> searchEtudiants(
            @RequestParam String query,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return etudiantService.searchByNomOrPrenom(query, page, size);
    }

    @GetMapping("/etudiants/phone")
    public List<EtudiantResponseDto> getEtudiantsByNumTel(@RequestParam String numTel) {
        return etudiantService.findByNumTel(numTel);
    }

}
