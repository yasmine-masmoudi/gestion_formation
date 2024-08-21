package com.example.formation.controllers;

import com.example.formation.dto.PresenceEtudiantRequestDto;
import com.example.formation.dto.PresenceParEtudiantDto;
import com.example.formation.dto.PresenceParSeanceDto;
import com.example.formation.services.fascade.PresenceEtudiantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/presences")
public class PresenceEtudiantController {

    private final PresenceEtudiantService presenceEtudiantService;

    @Autowired
    public PresenceEtudiantController(PresenceEtudiantService presenceEtudiantService) {
        this.presenceEtudiantService = presenceEtudiantService;
    }

    @PostMapping
    public ResponseEntity<PresenceParEtudiantDto> createPresence(@RequestBody PresenceEtudiantRequestDto presenceEtudiantRequestDto) {
        PresenceParEtudiantDto responseDto = presenceEtudiantService.save(presenceEtudiantRequestDto);
        return new ResponseEntity<>(responseDto, HttpStatus.CREATED);
    }

    @PutMapping("/{seanceId}/{etudiantId}")
    public ResponseEntity<PresenceParEtudiantDto> updatePresence(
            @RequestBody PresenceEtudiantRequestDto presenceEtudiantRequestDto,
            @PathVariable Long seanceId,
            @PathVariable Long etudiantId) {
        PresenceParEtudiantDto responseDto = presenceEtudiantService.update(presenceEtudiantRequestDto, seanceId, etudiantId);
        return new ResponseEntity<>(responseDto, HttpStatus.OK);
    }

    @DeleteMapping("/{seanceId}/{etudiantId}")
    public ResponseEntity<Void> deletePresence(@PathVariable Long seanceId, @PathVariable Long etudiantId) {
        presenceEtudiantService.delete(seanceId, etudiantId);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @GetMapping
    public ResponseEntity<List<PresenceParEtudiantDto>> getAllPresences() {
        List<PresenceParEtudiantDto> responseDtos = presenceEtudiantService.findAll();
        return new ResponseEntity<>(responseDtos, HttpStatus.OK);
    }

    @GetMapping("/{seanceId}/{etudiantId}")
    public ResponseEntity<PresenceParEtudiantDto> getPresenceById(@PathVariable Long seanceId, @PathVariable Long etudiantId) {
        PresenceParEtudiantDto responseDto = presenceEtudiantService.findById(seanceId, etudiantId);
        return new ResponseEntity<>(responseDto, HttpStatus.OK);
    }

    @GetMapping("/seance/{seanceId}")
    public ResponseEntity<List<PresenceParSeanceDto>> getPresencesBySeance(@PathVariable Long seanceId) {
        List<PresenceParSeanceDto> responseDtos = presenceEtudiantService.findBySeance(seanceId);
        return new ResponseEntity<>(responseDtos, HttpStatus.OK);
    }

    @GetMapping("/etudiant/{etudiantId}")
    public ResponseEntity<List<PresenceParEtudiantDto>> getPresencesByEtudiant(@PathVariable Long etudiantId) {
        List<PresenceParEtudiantDto> responseDtos = presenceEtudiantService.findByEtudiant(etudiantId);
        return new ResponseEntity<>(responseDtos, HttpStatus.OK);
    }
}
