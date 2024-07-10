package com.example.formation.controllers;

import com.example.formation.services.fascade.EtudiantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class EtudiantController {

    @Autowired
    private EtudiantService etudiantService;

}
