package com.example.formation.controllers;

import com.example.formation.dto.InstanceFormationRequestDto;
import com.example.formation.dto.InstanceFormationResponseDto;
import com.example.formation.services.fascade.InstanceFormationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/instanceFormations")
public class InstanceFormationController {

    private final InstanceFormationService instanceFormationService;

    @Autowired
    public InstanceFormationController(InstanceFormationService instanceFormationService) {
        this.instanceFormationService = instanceFormationService;
    }

    @PostMapping
    public ResponseEntity<InstanceFormationResponseDto> createInstanceFormation(@RequestBody InstanceFormationRequestDto requestDto) {
        InstanceFormationResponseDto responseDto = instanceFormationService.saveInstanceFormation(requestDto);
        return ResponseEntity.ok(responseDto);
    }

    @GetMapping("/{id}")
    public ResponseEntity<InstanceFormationResponseDto> getInstanceFormationById(@PathVariable Long id) {
        InstanceFormationResponseDto responseDto = instanceFormationService.findById(id);
        return ResponseEntity.ok(responseDto);
    }

    @GetMapping
    public ResponseEntity<List<InstanceFormationResponseDto>> getAllInstanceFormations() {
        List<InstanceFormationResponseDto> responseDtos = instanceFormationService.getAllInstanceFormations();
        return ResponseEntity.ok(responseDtos);
    }

    @PutMapping("/{id}")
    public ResponseEntity<InstanceFormationResponseDto> updateInstanceFormation(
            @PathVariable Long id,
            @RequestBody InstanceFormationRequestDto requestDto) {
        InstanceFormationResponseDto responseDto = instanceFormationService.updateInstanceFormation(requestDto, id);
        return ResponseEntity.ok(responseDto);
    }


    @GetMapping("/search/dateArchivage")
    public ResponseEntity<List<InstanceFormationResponseDto>> findByDateArchivage(@RequestParam String date) {
        List<InstanceFormationResponseDto> responseDtos = instanceFormationService.findBydate_archivage(date);
        return ResponseEntity.ok(responseDtos);
    }

    @GetMapping("/search/statut")
    public ResponseEntity<List<InstanceFormationResponseDto>> findByStatut(@RequestParam String statut) {
        List<InstanceFormationResponseDto> responseDtos = instanceFormationService.findbystatut(statut);
        return ResponseEntity.ok(responseDtos);
    }

    @GetMapping("/search/dateDebut")
    public ResponseEntity<List<InstanceFormationResponseDto>> findByDateDebut(@RequestParam String dateDebut) {
        List<InstanceFormationResponseDto> responseDtos = instanceFormationService.findbydatedebut(dateDebut);
        return ResponseEntity.ok(responseDtos);
    }

    @GetMapping("/search/session")
    public ResponseEntity<List<InstanceFormationResponseDto>> findBySession(@RequestParam int session) {
        List<InstanceFormationResponseDto> responseDtos = instanceFormationService.findbysession(session);
        return ResponseEntity.ok(responseDtos);
    }

    @GetMapping("/search/prix")
    public ResponseEntity<List<InstanceFormationResponseDto>> findByPrixBetween(@RequestParam int minPrix, @RequestParam double maxPrix) {
        List<InstanceFormationResponseDto> responseDtos = instanceFormationService.findbyprix(minPrix, (int) maxPrix);
        return ResponseEntity.ok(responseDtos);
    }

    @GetMapping("/search/dateFin")
    public ResponseEntity<List<InstanceFormationResponseDto>> findByDateFin(@RequestParam String dateFin) {
        List<InstanceFormationResponseDto> responseDtos = instanceFormationService.findbyfin(dateFin);
        return ResponseEntity.ok(responseDtos);
    }
}
