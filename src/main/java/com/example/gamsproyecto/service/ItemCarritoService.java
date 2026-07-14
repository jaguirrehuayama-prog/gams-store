package com.example.gamsproyecto.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.example.gamsproyecto.entities.ItemCarrito;
import com.example.gamsproyecto.repositories.ItemCarritoRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ItemCarritoService {
    private final ItemCarritoRepository repository;

    public List<ItemCarrito> findAll() {
        return repository.findAll();
    }

    public ItemCarrito findById(Integer id) {
        return repository.findById(id).orElse(null);
    }

    public ItemCarrito save(ItemCarrito itemCarrito) {
        return repository.save(itemCarrito);
    }

    public void deleteById(Integer id) {
        repository.deleteById(id);
    }
}