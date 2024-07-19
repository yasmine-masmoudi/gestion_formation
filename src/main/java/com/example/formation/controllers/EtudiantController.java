package com.example.formation.controllers;

import com.example.formation.dto.EtudiantRequestDto;
import com.example.formation.dto.EtudiantResponseDto;
import com.example.formation.models.EtudiantEntity;
import com.example.formation.services.fascade.EtudiantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/etudiants")
public class EtudiantController {

    @Autowired
    private EtudiantService etudiantService;


    @GetMapping("")
    public ResponseEntity<List<EtudiantResponseDto>>getEtudiants(){
        return new ResponseEntity<>(etudiantService.findAll() , HttpStatus.OK);
    }

    @PostMapping("")
    public ResponseEntity<EtudiantResponseDto>  save ( @RequestBody() EtudiantRequestDto clientRequestDto){
        EtudiantResponseDto etudiantResponseDto = etudiantService.save(clientRequestDto);
        return new ResponseEntity<>(etudiantResponseDto,HttpStatus.CREATED);
    }

    @DeleteMapping("/id/{id}")
    public ResponseEntity<?> delete(@PathVariable() Long id) {
        etudiantService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/archiver/{id}")
    public ResponseEntity<EtudiantEntity> archiverEtudiant(@PathVariable Long id) {

            EtudiantEntity etudiant = etudiantService.archiverEtudiant(id);
            return ResponseEntity.ok(etudiant);

    }

    @PutMapping("/{id}")
    public ResponseEntity<EtudiantResponseDto> update(@RequestBody() EtudiantRequestDto etudiantRequestDto,@PathVariable() Long id) {
        EtudiantResponseDto etudiantResponseDto = etudiantService.update(etudiantRequestDto, id);
        return ResponseEntity.accepted().body(etudiantResponseDto);
    }


    @GetMapping("/id/{id_etudiant}")
    public ResponseEntity<EtudiantResponseDto> findById(@PathVariable("id_etudiant") Long id) {
        EtudiantResponseDto etudiantResponseDto = etudiantService.findById(id);
        return ResponseEntity.ok(etudiantResponseDto);
    }


}
