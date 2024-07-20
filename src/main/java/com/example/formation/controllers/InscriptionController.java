package com.example.formation.controllers;

import com.example.formation.dto.InscriptionRequestDto;
import com.example.formation.dto.InscriptionResponseDto;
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
    public ResponseEntity<InscriptionResponseDto> createInscription(@RequestBody InscriptionRequestDto inscriptionRequestDto) {
        InscriptionResponseDto responseDto = inscriptionService.save(inscriptionRequestDto);
        return new ResponseEntity<>(responseDto, HttpStatus.CREATED);
    }

    @PutMapping("/{instFormationId}/{etudiantId}")
    public ResponseEntity<InscriptionResponseDto> updateInscription(
            @RequestBody InscriptionRequestDto inscriptionRequestDto,
            @PathVariable Long instFormationId,
            @PathVariable Long etudiantId) {
        InscriptionResponseDto responseDto = inscriptionService.update(inscriptionRequestDto, instFormationId, etudiantId);
        return new ResponseEntity<>(responseDto, HttpStatus.OK);
    }

    @PostMapping("/archive/{instFormationId}/{etudiantId}")
    public ResponseEntity<Void> archiveInscription(
            @PathVariable Long instFormationId,
            @PathVariable Long etudiantId) {
        inscriptionService.archiverInscription(instFormationId, etudiantId);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @GetMapping
    public ResponseEntity<List<InscriptionResponseDto>> getAllInscriptions() {
        List<InscriptionResponseDto> responseDtos = inscriptionService.findAll();
        return new ResponseEntity<>(responseDtos, HttpStatus.OK);
    }

    @GetMapping("/{instFormationId}/{etudiantId}")
    public ResponseEntity<InscriptionResponseDto> getInscriptionById(
            @PathVariable Long instFormationId,
            @PathVariable Long etudiantId) {
        InscriptionResponseDto responseDto = inscriptionService.findById(instFormationId, etudiantId);
        return new ResponseEntity<>(responseDto, HttpStatus.OK);
    }

    @DeleteMapping("/{instFormationId}/{etudiantId}")
    public ResponseEntity<Void> deleteInscription(
            @PathVariable Long instFormationId,
            @PathVariable Long etudiantId) {
        inscriptionService.deleteInscription(instFormationId, etudiantId);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

}
