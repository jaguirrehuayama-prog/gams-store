package com.example.gamsproyecto.repositories;

import com.example.gamsproyecto.entities.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaRepository extends JpaRepository<Categoria, Integer> {
}