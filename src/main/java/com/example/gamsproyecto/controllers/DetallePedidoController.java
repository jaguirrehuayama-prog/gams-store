package com.example.gamsproyecto.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import com.example.gamsproyecto.service.DetallePedidoService;
import lombok.RequiredArgsConstructor;

@Controller
@RequestMapping("detallepedido")
@RequiredArgsConstructor
public class DetallePedidoController {
    private final DetallePedidoService detallePedidoService;

    @GetMapping
    public String detallePedidoSel(Model model) {
        model.addAttribute("detalles", detallePedidoService.findAll());
        return "detallepedido";
    }
}