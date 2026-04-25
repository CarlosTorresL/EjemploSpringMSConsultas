package com.ejemplo.ms_paciente.service;

import com.ejemplo.ms_paciente.model.Paciente;
import com.ejemplo.ms_paciente.repository.PacienteRepository;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

public class PacienteServiceImpl implements PacienteService {

    @Autowired
    private PacienteRepository pacienteRepository;

    @Override
    public List<Paciente> findAll() {
        return (List<Paciente>)pacienteRepository.findAll();
    }

    @Override
    public Paciente findByRut(String rut) {
        return pacienteRepository.findByRut(rut);
    }
}
