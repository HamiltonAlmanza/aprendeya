package com.aprendeya.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.aprendeya.demo.model.EstadoValidacion;
import com.aprendeya.demo.model.ProductoServicio;
import com.aprendeya.demo.service.ProductoServicioService;

@RestController
@RequestMapping("/api/productos")
@CrossOrigin(origins = "*")
public class ProductoServicioController {

    @Autowired
    private ProductoServicioService service;

    @GetMapping
    public List<ProductoServicio> listar() {
        return service.listarTodos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductoServicio> buscar(@PathVariable Long id) {
        ProductoServicio producto = service.obtenerPorId(id);

        if (producto == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(producto);
    }

    @PostMapping
    public ProductoServicio crear(@RequestBody ProductoServicio producto) {
        producto.setEstado(EstadoValidacion.PENDIENTE);
        return service.guardar(producto);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductoServicio> actualizar(
            @PathVariable Long id,
            @RequestBody ProductoServicio datos) {

        ProductoServicio producto = service.obtenerPorId(id);

        if (producto == null) {
            return ResponseEntity.notFound().build();
        }

        producto.setTitulo(datos.getTitulo());
        producto.setDescripcion(datos.getDescripcion());
        producto.setPrecio(datos.getPrecio());
        producto.setCategoria(datos.getCategoria());

        // Regla del Sprint 2
        producto.setEstado(EstadoValidacion.PENDIENTE);

        return ResponseEntity.ok(service.guardar(producto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}/aprobar")
    public ResponseEntity<ProductoServicio> aprobar(@PathVariable Long id) {

        ProductoServicio producto = service.obtenerPorId(id);

        if (producto == null) {
            return ResponseEntity.notFound().build();
        }

        producto.setEstado(EstadoValidacion.APROBADO);

        return ResponseEntity.ok(service.guardar(producto));
    }

    @PutMapping("/{id}/rechazar")
    public ResponseEntity<ProductoServicio> rechazar(@PathVariable Long id) {

        ProductoServicio producto = service.obtenerPorId(id);

        if (producto == null) {
            return ResponseEntity.notFound().build();
        }

        producto.setEstado(EstadoValidacion.RECHAZADO);

        return ResponseEntity.ok(service.guardar(producto));
    }
}