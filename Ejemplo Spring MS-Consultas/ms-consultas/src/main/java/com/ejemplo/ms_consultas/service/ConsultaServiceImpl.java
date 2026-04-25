package com.ejemplo.ms_consultas.service;

import com.ejemplo.ms_consultas.client.ExistRut;
import com.ejemplo.ms_consultas.model.Consulta;
import com.ejemplo.ms_consultas.repository.ConsultaRepository;
import com.netflix.discovery.converters.Auto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ConsultaServiceImpl implements ConsultaService {

    @Autowired
    private ConsultaRepository consultaRepository;

    @Autowired
    private ExistRut existRut;
    @Override
    public List<Consulta> findAll() {
        return (List<Consulta>) consultaRepository.findAll();
    }

    @Override
    public Consulta save(Consulta consulta) {
       Optional<?> optionaConsulta = existRut.findByRut(consulta.getRut());

       if (optionaConsulta.isPresent()) {
           return consultaRepository.save(consulta);
       }else{
           throw new RuntimeException("No se encontro el rut");
       }
    }
}
