package com.example.formation.controllers;

import com.example.formation.dto.TrancheRequestDto;
import com.example.formation.dto.TrancheResponseDto;
import com.example.formation.services.fascade.TrancheService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tranches")
@Validated
public class TrancheController {

    private final TrancheService trancheService;

    @Autowired
    public TrancheController(TrancheService trancheService) {
        this.trancheService = trancheService;
    }

    @PostMapping
    public ResponseEntity<TrancheResponseDto> createTranche( @RequestBody TrancheRequestDto trancheRequestDto) {
        TrancheResponseDto responseDto = trancheService.save(trancheRequestDto);
        return new ResponseEntity<>(responseDto, HttpStatus.CREATED);
    }

    @PutMapping("/{trancheId}")
    public ResponseEntity<TrancheResponseDto> updateTranche(
            @Valid @RequestBody TrancheRequestDto trancheRequestDto,
            @PathVariable Long trancheId) {
        TrancheResponseDto responseDto = trancheService.update(trancheRequestDto, trancheId);
        return new ResponseEntity<>(responseDto, HttpStatus.OK);
    }

    @DeleteMapping("/{trancheId}")
    public ResponseEntity<Void> deleteTranche(@PathVariable Long trancheId) {
        trancheService.delete(trancheId);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @GetMapping("/{trancheId}")
    public ResponseEntity<TrancheResponseDto> getTrancheById(@PathVariable Long trancheId) {
        TrancheResponseDto responseDto = trancheService.findById(trancheId);
        return new ResponseEntity<>(responseDto, HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<List<TrancheResponseDto>> getAllTranches() {
        List<TrancheResponseDto> responseDtos = trancheService.findAll();
        return new ResponseEntity<>(responseDtos, HttpStatus.OK);
    }

    // Nouvelle méthode pour archiver une tranche
    @PutMapping("/archiver/{trancheId}")
    public ResponseEntity<TrancheResponseDto> archiverTranche(@PathVariable Long trancheId) {
        TrancheResponseDto responseDto = trancheService.archiver(trancheId);
        return new ResponseEntity<>(responseDto, HttpStatus.OK);
    }

    // Nouvelle méthode pour obtenir toutes les tranches archivées
    @GetMapping("/archived")
    public ResponseEntity<List<TrancheResponseDto>> getArchivedTranches() {
        List<TrancheResponseDto> responseDtos = trancheService.findArchived();
        return new ResponseEntity<>(responseDtos, HttpStatus.OK);
    }
}
