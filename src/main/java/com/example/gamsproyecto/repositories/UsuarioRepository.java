// UsuarioRepository.java
package com.example.gamsproyecto.repositories;

import com.example.gamsproyecto.entities.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository 
public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {
    // para el correo
    Optional<Usuario> findByEmail(String email);
    
    // Campo 
    List<Usuario> findByNombre(String nombre); 
}