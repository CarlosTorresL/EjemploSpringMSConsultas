package com.ejemplo.ms_consultas.controller;

import com.ejemplo.ms_consultas.model.Consulta;
import com.ejemplo.ms_consultas.service.ConsultaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/consultas")
public class ConsultaController {

    @Autowired
    private ConsultaService consultaService;
    //Listado de consultas
    @GetMapping
    public ResponseEntity<?> getConsultas() {
        return ResponseEntity.ok(consultaService.findAll()) ;
    }
    //Nueva consulta y validacion
    @PostMapping
    public ResponseEntity<?> createConsulta(@Valid @RequestBody Consulta consulta) {
        return ResponseEntity.status(HttpStatus.CREATED).body(consultaService.save(consulta));
    }

}
