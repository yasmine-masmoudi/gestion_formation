package com.example.formation.controllers;

import com.example.formation.dto.SessionRequestDto;
import com.example.formation.dto.SessionResponseDto;
import com.example.formation.services.fascade.SessionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.time.LocalDate;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@RestController
@RequestMapping("/sessions")
@Validated // Assure que les validations sont prises en compte
public class SessionController {

    private final SessionService sessionService;

    @Autowired
    public SessionController(SessionService sessionService) {
        this.sessionService = sessionService;
    }

    @PostMapping
    public ResponseEntity<SessionResponseDto> createSession(@Valid @RequestBody SessionRequestDto sessionRequestDto) {
        SessionResponseDto responseDto = sessionService.save(sessionRequestDto);
        return new ResponseEntity<>(responseDto, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<SessionResponseDto> updateSession(
            @Valid @RequestBody SessionRequestDto sessionRequestDto,
            @PathVariable Long id) {
        SessionResponseDto responseDto = sessionService.update(sessionRequestDto, id);
        return new ResponseEntity<>(responseDto, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSession(@PathVariable Long id) {
        sessionService.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @GetMapping
    public ResponseEntity<Page<SessionResponseDto>> getAllSessions(
            @RequestParam(value = "statut", required = false) String statut,
            @RequestParam(value = "debutAfter", required = false) LocalDate debutAfter,
            @RequestParam(value = "finBefore", required = false) LocalDate finBefore,
            Pageable pageable) {
        Page<SessionResponseDto> responseDtos = sessionService.findAll(statut, debutAfter, finBefore, pageable);
        return new ResponseEntity<>(responseDtos, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<SessionResponseDto> getSessionById(@PathVariable Long id) {
        SessionResponseDto responseDto = sessionService.findById(id);
        return new ResponseEntity<>(responseDto, HttpStatus.OK);
    }

    @PutMapping("/archiver/{id}")
    public ResponseEntity<SessionResponseDto> archiverSession(@PathVariable Long id) {
        SessionResponseDto responseDto = sessionService.archiver(id);
        return new ResponseEntity<>(responseDto, HttpStatus.OK);
    }

    @GetMapping("/archives")
    public ResponseEntity<List<SessionResponseDto>> getArchivedSessions() {
        List<SessionResponseDto> responseDtos = sessionService.findArchived();
        return new ResponseEntity<>(responseDtos, HttpStatus.OK);
    }

    @GetMapping("/current")
    public ResponseEntity<List<SessionResponseDto>> getCurrentSessions() {
        List<SessionResponseDto> responseDtos = sessionService.findCurrentSessions();
        return new ResponseEntity<>(responseDtos, HttpStatus.OK);
    }

    @PutMapping("/metrics/{sessionId}")
    public ResponseEntity<Void> updateSessionMetrics(@PathVariable Long sessionId) {
        sessionService.updateSessionMetrics(sessionId);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
