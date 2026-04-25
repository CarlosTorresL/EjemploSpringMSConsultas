package com.ejemplo.ms_consultas.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.Optional;


//Encuentra en eureka este nombre
//Agregando comentario
@FeignClient(name = "ms-paciente")
public interface ExistRut {

    @GetMapping("/api/pacientes/{rut}")
    Optional<?> findByRut(@PathVariable String rut);
}
