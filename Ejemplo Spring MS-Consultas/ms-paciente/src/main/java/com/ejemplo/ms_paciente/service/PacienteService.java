package com.ejemplo.ms_paciente.service;

import com.ejemplo.ms_paciente.model.Paciente;

import java.util.List;

public interface PacienteService {
    public List<Paciente> findAll();
    public Paciente findByRut(String rut);
}
