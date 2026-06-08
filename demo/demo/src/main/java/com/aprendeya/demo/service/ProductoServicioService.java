package com.aprendeya.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.aprendeya.demo.model.ProductoServicio;
import com.aprendeya.demo.repository.ProductoServicioRepository;

@Service
public class ProductoServicioService {

    @Autowired
    private ProductoServicioRepository repository;

    public ProductoServicio guardar(ProductoServicio producto) {
        return repository.save(producto);
    }

    public List<ProductoServicio> listarTodos() {
        return repository.findAll();
    }

    public ProductoServicio obtenerPorId(Long id) {
        return repository.findById(id).orElse(null);
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}