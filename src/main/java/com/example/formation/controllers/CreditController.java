package com.example.formation.controllers;

import com.example.formation.dto.CreditRequestDto;
import com.example.formation.dto.CreditResponseDto;
import com.example.formation.services.fascade.CreditService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/credits")
public class CreditController {

    @Autowired
    private CreditService creditService;

    // Create a new credit
    @PostMapping
    public ResponseEntity<CreditResponseDto> createCredit(@RequestBody CreditRequestDto creditRequestDto) {
        CreditResponseDto createdCredit = creditService.createCredit(creditRequestDto);
        return new ResponseEntity<>(createdCredit, HttpStatus.CREATED);
    }

    // Archive a credit by ID
    @PatchMapping("/{id}/archive")
    public ResponseEntity<CreditResponseDto> archiveCredit(@PathVariable("id") Long creditId) {
        CreditResponseDto archivedCredit = creditService.archiveCredit(creditId);
        return ResponseEntity.ok(archivedCredit);
    }

    // Update a credit by ID
    @PutMapping("/{id}")
    public ResponseEntity<CreditResponseDto> updateCredit(
            @PathVariable("id") Long creditId,
            @RequestBody CreditRequestDto creditRequestDto) {
        CreditResponseDto updatedCredit = creditService.updateCredit(creditId, creditRequestDto);
        return ResponseEntity.ok(updatedCredit);
    }

    // Get all credits by formateur ID
    @GetMapping("/formateur/{formateurId}")
    public ResponseEntity<List<CreditResponseDto>> getCreditsByFormateur(@PathVariable("formateurId") Long formateurId) {
        List<CreditResponseDto> credits = creditService.getCreditsByFormateur(formateurId);
        return ResponseEntity.ok(credits);
    }

    // Get all credits
    @GetMapping
    public ResponseEntity<List<CreditResponseDto>> findAllCredits() {
        List<CreditResponseDto> credits = creditService.findAllCredits();
        return ResponseEntity.ok(credits);
    }

    // Get all archived credits
    @GetMapping("/archived")
    public ResponseEntity<List<CreditResponseDto>> getArchivedCredits() {
        List<CreditResponseDto> archivedCredits = creditService.getArchivedCredits();
        return ResponseEntity.ok(archivedCredits);
    }

    // Get a credit by ID
    @GetMapping("/{id}")
    public ResponseEntity<CreditResponseDto> findCreditById(@PathVariable("id") Long creditId) {
        CreditResponseDto credit = creditService.findCreditById(creditId);
        return ResponseEntity.ok(credit);
    }

    // Delete a credit by ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCredit(@PathVariable("id") Long creditId) {
        creditService.deleteCredit(creditId);
        return ResponseEntity.noContent().build();
    }
    @GetMapping("/filter")
    public ResponseEntity<List<CreditResponseDto>> filterCredits(
            @RequestParam(required = false) String statut,
            @RequestParam(required = false) String type,
            @RequestParam(required = false) String startDate,
            @RequestParam(required = false) String endDate,
            @RequestParam(required = false) Double montantComplet) {

        List<CreditResponseDto> result = creditService.filterCredits(statut, type, startDate, endDate, montantComplet);
        return ResponseEntity.ok(result);
    }

}
