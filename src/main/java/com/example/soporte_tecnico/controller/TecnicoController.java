package com.example.soporte_tecnico.controller;

import com.example.soporte_tecnico.model.Tecnico;
import com.example.soporte_tecnico.service.TecnicoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/tecnicos") 
public class TecnicoController {

    private final TecnicoService tecnicoService;

    public TecnicoController(TecnicoService tecnicoService) {
        this.tecnicoService = tecnicoService;
    }

    @PostMapping
    public ResponseEntity<Tecnico> guardarTecnico(@Valid @RequestBody Tecnico tecnico) {
        Tecnico nuevoTecnico = tecnicoService.guardar(tecnico);
        return new ResponseEntity<>(nuevoTecnico, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Tecnico>> buscarTodos() {
        List<Tecnico> tecnicos = tecnicoService.buscarTodos();
        return new ResponseEntity<>(tecnicos, HttpStatus.OK);
    }
    
}