package com.example.gamsproyecto.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.example.gamsproyecto.entities.Categoria;
import com.example.gamsproyecto.service.CategoriaService;
import lombok.RequiredArgsConstructor;

@Controller
@RequestMapping("/categoria")
@RequiredArgsConstructor
public class CategoriaController {
    private final CategoriaService categoriaService;

    // Listar todas las categorías
    @GetMapping
    public String listarCategorias(Model model) {
        model.addAttribute("categorias", categoriaService.findAll());
        return "categoria";
    }

    // Mostrar formulario para nueva categoría
    @GetMapping("/nuevo")
    public String mostrarFormularioNuevaCategoria(Model model) {
        model.addAttribute("categoria", new Categoria());
        return "categoria_form";
    }

    // Guardar nueva categoría
    @PostMapping("/guardar")
    public String guardarCategoria(@ModelAttribute Categoria categoria) {
        categoriaService.save(categoria);
        return "redirect:/categoria";
    }

    // Mostrar formulario para editar categoría
    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditarCategoria(@PathVariable Integer id, Model model) {
        Categoria categoria = categoriaService.findById(id).orElse(new Categoria());
        model.addAttribute("categoria", categoria);
        return "categoria_form";
    }

    // Actualizar categoría
    @PostMapping("/actualizar")
    public String actualizarCategoria(@ModelAttribute Categoria categoria) {
        categoriaService.update(categoria);
        return "redirect:/categoria";
    }

    // Eliminar categoría
    @GetMapping("/eliminar/{id}")
    public String eliminarCategoria(@PathVariable Integer id) {
        categoriaService.deleteById(id);
        return "redirect:/categoria";
    }
}