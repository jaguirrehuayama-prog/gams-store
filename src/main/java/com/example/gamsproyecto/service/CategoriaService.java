package com.example.gamsproyecto.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.gamsproyecto.entities.Categoria;
import com.example.gamsproyecto.repositories.CategoriaRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CategoriaService {
    private final CategoriaRepository repository;

    // Listar todas las categorías
    public List<Categoria> findAll() {
        return repository.findAll();
    }

    // Buscar por ID
    public Optional<Categoria> findById(Integer id) {
        return repository.findById(id);
    }

    // Guardar nueva categoría
    public Categoria save(Categoria categoria) {
        return repository.save(categoria);
    }

    // Actualizar categoría existente
    public Categoria update(Categoria categoria) {
        return repository.save(categoria);
    }

    // Eliminar por ID
    public void deleteById(Integer id) {
        repository.deleteById(id);
    }
}