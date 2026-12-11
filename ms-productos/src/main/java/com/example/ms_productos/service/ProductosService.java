package com.example.ms_productos.service;

import static net.logstash.logback.argument.StructuredArguments.keyValue;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.ms_productos.dto.ProductosDTO;
import com.example.ms_productos.model.Productos;
import com.example.ms_productos.repository.ProductosRepository;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProductosService {

    private final ProductosRepository productosRepository;

    public Productos crear(ProductosDTO dto) {
        log.info("Crear producto", keyValue("nombre", dto.getNombre()));


        Productos p = new Productos(null,dto.getNombre(),dto.getCategoria(), 
        dto.getDetalle(), dto.getPrecio(), dto.getCantidad());
 
        return productosRepository.save(p);
    }

    public List<Productos> listar() {
        log.info("Listar Productos");
        return productosRepository.findAll();
    }

    public Productos obtener( Long id) {              
        log.info("Obtener Producto", keyValue("id", id));

        return productosRepository.findById(id)
            .orElseThrow(() -> new EntityNotFoundException("Producto no encontrado"));
    }

    public Productos actualizar(Long id, ProductosDTO dto) { 
        log.info("Actualizar Producto", keyValue("id", id));

        Productos p = obtener(id);  
        p.setNombre(dto.getNombre());
        p.setCategoria(dto.getCategoria());
        p.setDetalle(dto.getDetalle());
        p.setPrecio(dto.getPrecio());
        p.setCantidad(dto.getCantidad());

        return productosRepository.save(p);
    }

    public void eliminar(Long id) {
        log.warn("Eliminar Producto", keyValue("id", id));
        productosRepository.deleteById(id);
    }
}
