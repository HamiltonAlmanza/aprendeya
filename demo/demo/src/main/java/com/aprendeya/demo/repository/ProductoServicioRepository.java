package com.aprendeya.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.aprendeya.demo.model.ProductoServicio;

@Repository
public interface ProductoServicioRepository extends JpaRepository<ProductoServicio, Long> {

}