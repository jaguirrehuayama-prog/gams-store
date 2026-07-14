//prooductoService.java
package com.example.gamsproyecto.service;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.gamsproyecto.entities.Producto;
import com.example.gamsproyecto.repositories.ProductoRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductoService {

    private final ProductoRepository repository;

    // Método para obtener todos los productos (activos e inactivos)
    public List<Producto> findAll() { // <-- Agrega este método
        return repository.findAll();
    }

    // Método para obtener solo productos activos
    public List<Producto> findAllActive() {
        return repository.findByActivo(true);
    }

    // Método para encontrar por ID (puede devolver también inactivos si es necesario)
    public Optional<Producto> findById(Integer id) {
        return repository.findById(id);
    }

    public Producto save(Producto producto) {
        return repository.save(producto);
    }

    // Implementación de soft delete
    @Transactional
    public void softDeleteById(Integer id) {
        Optional<Producto> productoOptional = repository.findById(id);
        if (productoOptional.isPresent()) {
            Producto producto = productoOptional.get();
            producto.setActivo(false); // Marcar como inactivo en lugar de eliminar
            repository.save(producto);
        }
    }
}