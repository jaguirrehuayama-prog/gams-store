package com.example.gamsproyecto.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.example.gamsproyecto.entities.DetallePedido;
import com.example.gamsproyecto.repositories.DetallePedidoRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class DetallePedidoService {
    private final DetallePedidoRepository repository;

    public List<DetallePedido> findAll() {
        return repository.findAll();
    }
    
    public DetallePedido findById(Integer id) {
        return repository.findById(id).orElse(null);
    }

    public DetallePedido save(DetallePedido detallePedido) {
        return repository.save(detallePedido);
    }

    public void deleteById(Integer id) {
        repository.deleteById(id);
    }
}