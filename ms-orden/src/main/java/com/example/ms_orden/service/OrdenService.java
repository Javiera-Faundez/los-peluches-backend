package com.example.ms_orden.service;

import static net.logstash.logback.argument.StructuredArguments.keyValue;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.ms_orden.dto.OrdenDTO;
import com.example.ms_orden.model.Orden;
import com.example.ms_orden.repository.OrdenRepository;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrdenService {

    private final OrdenRepository ordenRepository;

    public Orden crear(OrdenDTO dto) {
        log.info("Crear orden", keyValue("nombre", dto.getNombreCliente()));


        Orden o = new Orden(null,dto.getFecha(),dto.getNombreCliente(),dto.getEstado(), 
        dto.getTotal());
 
        return ordenRepository.save(o);
    }

    public List<Orden> listar() {
        log.info("Listar Ordenes");
        return ordenRepository.findAll();
    }

    public Orden obtener( Long id) {              
        log.info("Obtener Orden", keyValue("id", id));

        return ordenRepository.findById(id)
            .orElseThrow(() -> new EntityNotFoundException("Orden no encontrada"));
    }

    public Orden actualizar(Long id, OrdenDTO dto) { 
        log.info("Actualizar Orden", keyValue("id", id));

        Orden o = obtener(id);  
        o.setNombreCliente(dto.getNombreCliente());
        o.setEstado(dto.getEstado());
        o.setTotal(dto.getTotal());
        o.setFecha(dto.getFecha());

        return ordenRepository.save(o);
    }

    public void eliminar(Long id) {
        log.warn("Eliminar Orden", keyValue("id", id));
        ordenRepository.deleteById(id);
    }
}
