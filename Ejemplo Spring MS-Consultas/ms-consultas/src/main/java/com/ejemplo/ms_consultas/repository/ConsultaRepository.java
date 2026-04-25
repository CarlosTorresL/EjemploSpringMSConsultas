package com.ejemplo.ms_consultas.repository;

import com.ejemplo.ms_consultas.model.Consulta;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ConsultaRepository extends CrudRepository<Consulta, Long> {
}
