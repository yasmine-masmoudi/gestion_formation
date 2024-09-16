package com.example.formation.controllers;

import com.example.formation.dto.TrancheRequestDto;
import com.example.formation.dto.TrancheResponseDto;
import com.example.formation.services.fascade.TrancheService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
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
    public ResponseEntity<TrancheResponseDto> createTranche(@Valid @RequestBody TrancheRequestDto trancheRequestDto) {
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
    public ResponseEntity<List<TrancheResponseDto>> getAllTranches(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String statut,
            @RequestParam(required = false) Double valeur,
            @RequestParam(required = false) String type,
            @RequestParam(required = false) String dateCreation) { // Exemple de nouveau filtre

        Pageable pageable = PageRequest.of(page, size);
        List<TrancheResponseDto> responseDtos = trancheService.findAll(pageable, statut, valeur, type);
        return new ResponseEntity<>(responseDtos, HttpStatus.OK);
    }

    @PutMapping("/archiver/{trancheId}")
    public ResponseEntity<TrancheResponseDto> archiverTranche(@PathVariable Long trancheId) {
        TrancheResponseDto responseDto = trancheService.archiver(trancheId);
        return new ResponseEntity<>(responseDto, HttpStatus.OK);
    }

    @GetMapping("/archived")
    public ResponseEntity<List<TrancheResponseDto>> getArchivedTranches() {
        List<TrancheResponseDto> responseDtos = trancheService.findArchived();
        return new ResponseEntity<>(responseDtos, HttpStatus.OK);
    }
}
