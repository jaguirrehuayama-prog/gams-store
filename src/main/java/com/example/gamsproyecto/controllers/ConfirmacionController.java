package com.example.gamsproyecto.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import com.example.gamsproyecto.service.ItemCarritoService;
import lombok.RequiredArgsConstructor;

@Controller
@RequestMapping("confirmacion")
@RequiredArgsConstructor
public class ConfirmacionController {
    private final ItemCarritoService itemCarritoService;

    @GetMapping
    public String itemCarritoSel(Model model) {
        model.addAttribute("confirmacion", itemCarritoService.findAll());
        return "confirmacion";
    }
}