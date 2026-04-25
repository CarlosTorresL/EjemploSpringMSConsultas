package com.ejemplo.ms_paciente.controller;

import com.ejemplo.ms_paciente.model.Paciente;
import com.ejemplo.ms_paciente.repository.PacienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/pacientes")
public class PacienteController {
    @Autowired
    private PacienteRepository pacienteRepository;

    @GetMapping
    public ResponseEntity<?> findAll() {
        return ResponseEntity.ok(pacienteRepository.findAll());
    }

    @GetMapping("/{rut}")
    public ResponseEntity<?> findByRut(@PathVariable String rut) {
        return ResponseEntity.ok(pacienteRepository.findByRut(rut));
    }
}
