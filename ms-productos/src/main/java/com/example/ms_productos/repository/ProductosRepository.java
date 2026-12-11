package com.example.ms_productos.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.ms_productos.model.Productos;

public interface ProductosRepository extends JpaRepository<Productos, Long>{

}
