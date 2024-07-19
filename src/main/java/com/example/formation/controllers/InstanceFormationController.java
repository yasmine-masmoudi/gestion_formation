/*package com.example.formation.controllers;

import com.example.formation.dto.InstanceFormationRequestDto;
import com.example.formation.dto.InstanceFormationResponseDto;
import com.example.formation.services.fascade.InstanceFormationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/api/instance-formations")
public class InstanceFormationController {

    private final InstanceFormationService instanceFormationService;

    @Autowired
    public InstanceFormationController(InstanceFormationService instanceFormationService) {
        this.instanceFormationService = instanceFormationService;
    }

    @PostMapping
    public ResponseEntity<InstanceFormationResponseDto> createInstanceFormation(@RequestBody InstanceFormationRequestDto instanceFormationRequestDto) {
        InstanceFormationResponseDto createdInstance = instanceFormationService.saveInstanceFormation(instanceFormationRequestDto);
        return new ResponseEntity<>(createdInstance, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<InstanceFormationResponseDto> updateInstanceFormation(@PathVariable Long id, @RequestBody InstanceFormationRequestDto instanceFormationRequestDto) {
        InstanceFormationResponseDto updatedInstance = instanceFormationService.updateInstanceFormation(id, instanceFormationRequestDto);
        if (updatedInstance != null) {
            return new ResponseEntity<>(updatedInstance, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<InstanceFormationResponseDto> getInstanceFormationById(@PathVariable Long id) {
        InstanceFormationResponseDto instanceFormation = instanceFormationService.findById(id);
        if (instanceFormation != null) {
            return new ResponseEntity<>(instanceFormation, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteInstanceFormation(@PathVariable Long id) {
        instanceFormationService.deleteInstanceFormation(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @GetMapping("/statut/{statut}")
    public ResponseEntity<List<InstanceFormationResponseDto>> getInstancesByStatut(@PathVariable String statut) {
        List<InstanceFormationResponseDto> instances = instanceFormationService.findByStatut(statut);
        return new ResponseEntity<>(instances, HttpStatus.OK);
    }

    @GetMapping("/date-debut")
    public ResponseEntity<List<InstanceFormationResponseDto>> getInstancesByDebutBetween(@RequestParam Date startDate, @RequestParam Date endDate) {
        List<InstanceFormationResponseDto> instances = instanceFormationService.findByDebutBetween(startDate, endDate);
        return new ResponseEntity<>(instances, HttpStatus.OK);
    }

    @GetMapping("/formation/{formationId}")
    public ResponseEntity<List<InstanceFormationResponseDto>> getInstancesByFormationId(@PathVariable Long formationId) {
        List<InstanceFormationResponseDto> instances = instanceFormationService.findByFormationId(formationId);
        return new ResponseEntity<>(instances, HttpStatus.OK);
    }

    @GetMapping("/prix")
    public ResponseEntity<List<InstanceFormationResponseDto>> getInstancesByPrixBetween(@RequestParam double minPrice, @RequestParam double maxPrice) {
        List<InstanceFormationResponseDto> instances = instanceFormationService.findByPrixBetween(minPrice, maxPrice);
        return new ResponseEntity<>(instances, HttpStatus.OK);
    }

    @GetMapping("/statut-date")
    public ResponseEntity<List<InstanceFormationResponseDto>> getInstancesByStatutAndDate(@RequestParam String statut, @RequestParam Date currentDate1, @RequestParam Date currentDate2) {
        List<InstanceFormationResponseDto> instances = instanceFormationService.findByStatutAndDebutBeforeAndFinAfter(statut, currentDate1, currentDate2);
        return new ResponseEntity<>(instances, HttpStatus.OK);
    }

    @GetMapping("/date-creation")
    public ResponseEntity<List<InstanceFormationResponseDto>> getInstancesByDateCreationAfter(@RequestParam Date date) {
        List<InstanceFormationResponseDto> instances = instanceFormationService.findByDateCreationAfter(date);
        return new ResponseEntity<>(instances, HttpStatus.OK);
    }

    @GetMapping("/date-archivage")
    public ResponseEntity<List<InstanceFormationResponseDto>> getInstancesByDateArchivageAfter(@RequestParam Date date) {
        List<InstanceFormationResponseDto> instances = instanceFormationService.findByDateArchivageAfter(date);
        return new ResponseEntity<>(instances, HttpStatus.OK);
    }

    @GetMapping("/nbre-heures")
    public ResponseEntity<List<InstanceFormationResponseDto>> getInstancesByNbreHeures(@RequestParam int nbreHeures) {
        List<InstanceFormationResponseDto> instances = instanceFormationService.findByNbreHeures(nbreHeures);
        return new ResponseEntity<>(instances, HttpStatus.OK);
    }

    @GetMapping("/session")
    public ResponseEntity<List<InstanceFormationResponseDto>> getInstancesBySession(@RequestParam int session) {
        List<InstanceFormationResponseDto> instances = instanceFormationService.findBySession(session);
        return new ResponseEntity<>(instances, HttpStatus.OK);
    }

    @GetMapping("/formation-titre")
    public ResponseEntity<List<InstanceFormationResponseDto>> getInstancesByFormationTitre(@RequestParam String titre) {
        List<InstanceFormationResponseDto> instances = instanceFormationService.findByFormationTitre(titre);
        return new ResponseEntity<>(instances, HttpStatus.OK);
    }
}*/
