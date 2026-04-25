package com.ejemplo.ms_consultas.service;

import com.ejemplo.ms_consultas.model.Consulta;

import java.util.List;

public interface ConsultaService {
    public List<Consulta> findAll();
    public Consulta save(Consulta consulta);
}
