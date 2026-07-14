package com.example.gamsproyecto.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.example.gamsproyecto.entities.Pedido;
import com.example.gamsproyecto.repositories.PedidoRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PedidoService {
    private final PedidoRepository repository;

    public List<Pedido> findAll() {
        return repository.findAll();
    }

    public Pedido findById(Integer id) {
        return repository.findById(id).orElse(null);
    }

    public Pedido save(Pedido pedido) {
        return repository.save(pedido);
    }

    public void deleteById(Integer id) {
        repository.deleteById(id);
    }
}