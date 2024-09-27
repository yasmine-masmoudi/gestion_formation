package com.example.formation.controllers;

import com.example.formation.dto.PresenceEtudiantRequestDto;
import com.example.formation.dto.PresenceParEtudiantDto;
import com.example.formation.dto.PresenceParSeanceDto;
import com.example.formation.services.fascade.PresenceEtudiantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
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
    public ResponseEntity<PresenceParEtudiantDto> createPresence(
            @Valid @RequestBody PresenceEtudiantRequestDto presenceEtudiantRequestDto) {
        PresenceParEtudiantDto responseDto = presenceEtudiantService.save(presenceEtudiantRequestDto);
        return new ResponseEntity<>(responseDto, HttpStatus.CREATED);
    }

    @PutMapping("/{seanceId}/{etudiantId}")
    public ResponseEntity<PresenceParEtudiantDto> updatePresence(
            @Valid @RequestBody PresenceEtudiantRequestDto presenceEtudiantRequestDto,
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

    @GetMapping("/seance/{seanceId}/presence")
    public ResponseEntity<List<PresenceParSeanceDto>> getPresencesBySeanceAndPresence(
            @PathVariable Long seanceId,
            @RequestParam boolean presence,
            @RequestParam int page,
            @RequestParam int size,
            @RequestParam String sortField) {
        List<PresenceParSeanceDto> responseDtos = presenceEtudiantService.findBySeanceAndPresence(seanceId, presence, page, size, sortField);
        return new ResponseEntity<>(responseDtos, HttpStatus.OK);
    }

    @GetMapping("/etudiant/{etudiantId}/presence")
    public ResponseEntity<List<PresenceParEtudiantDto>> getPresencesByEtudiantAndPresence(
            @PathVariable Long etudiantId,
            @RequestParam boolean presence,
            @RequestParam int page,
            @RequestParam int size,
            @RequestParam String sortField) {
        List<PresenceParEtudiantDto> responseDtos = presenceEtudiantService.findByEtudiantAndPresence(etudiantId, presence, page, size, sortField);
        return new ResponseEntity<>(responseDtos, HttpStatus.OK);
    }

    @GetMapping("/filter")
    public ResponseEntity<Page<PresenceParEtudiantDto>> getPresencesWithFilters(
            @RequestParam(required = false) Long etudiantId,
            @RequestParam(required = false) Long seanceId,
            @RequestParam(required = false) Boolean presence,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortField) {

        Page<PresenceParEtudiantDto> presences = presenceEtudiantService.findAllWithFilters(etudiantId, seanceId, presence, page, size, sortField);
        return new ResponseEntity<>(presences, HttpStatus.OK);
    }
}
