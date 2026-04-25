package com.ejemplo.ms_paciente.repository;

import com.ejemplo.ms_paciente.model.Paciente;
import org.springframework.data.repository.CrudRepository;

public interface PacienteRepository extends CrudRepository<Paciente, Long> {
    public Paciente findByRut(String rut);
}
