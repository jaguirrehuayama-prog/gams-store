package com.example.gamsproyecto.repositories;

import com.example.gamsproyecto.entities.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PedidoRepository extends JpaRepository<Pedido, Integer> {
}