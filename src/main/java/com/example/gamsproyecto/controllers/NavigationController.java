package com.example.gamsproyecto.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import com.example.gamsproyecto.service.ProductoService;
import org.springframework.web.bind.annotation.GetMapping;


@Controller
@RequestMapping

public class NavigationController {
    private final ProductoService productoService;

    public NavigationController(ProductoService productoService) {
        this.productoService = productoService;
    }

    @GetMapping
    public String Inicio(Model model){
        model.addAttribute("descuentoActivo",false);
        return "inicio";
    }


    @GetMapping("/conocenos")
    public String conocenos(){
        return "conocenos";
    }

    @GetMapping("/hombres")
    public String productosHombres(Model model) {
        model.addAttribute("productos", productoService.findAll().stream()
            .filter(p -> p.getCategoria() != null && p.getCategoria().getId() == 1)
            .toList());
        return "Producto";
    }
    
    @GetMapping("/anime")
    public String anime(Model model){
        model.addAttribute("productos", productoService.findAll().stream()
            .filter(p -> p.getCategoria() != null && p.getCategoria().getId() == 3)
            .toList());
        return "anime";
    }

    @GetMapping("/ninos")
    public String ninos(Model model){
        model.addAttribute("productos", productoService.findAll().stream()
            .filter(p -> p.getCategoria() != null && p.getCategoria().getId() == 2)
            .toList());
        return "ninos";
    }

    @GetMapping("/deporte")
    public String deporte(Model model){
        model.addAttribute("productos", productoService.findAll().stream()
            .filter(p -> p.getCategoria() != null && p.getCategoria().getId() == 4)
            .toList());
        return "deporte";
    }

    
}
