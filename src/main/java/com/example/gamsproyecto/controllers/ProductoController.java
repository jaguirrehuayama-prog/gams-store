package com.example.gamsproyecto.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.example.gamsproyecto.entities.Producto;
import com.example.gamsproyecto.service.ProductoService;
import com.example.gamsproyecto.service.CategoriaService;
import lombok.RequiredArgsConstructor;

@Controller
@RequestMapping("/producto")
@RequiredArgsConstructor
public class ProductoController {
    private final ProductoService productoService;
    private final CategoriaService categoriaService;

    // Listar solo productos activos
    @GetMapping
    public String listarProductos(Model model) {
        model.addAttribute("productos", productoService.findAllActive());
        model.addAttribute("categorias", categoriaService.findAll());
        return "producto";
    }

    // Mostrar formulario para nuevo producto
    @GetMapping("/nuevo")
    public String mostrarFormularioNuevoProducto(Model model) {
        model.addAttribute("producto", new Producto());
        model.addAttribute("categorias", categoriaService.findAll());
        return "producto_form";
    }

    // Guardar nuevo producto
    @PostMapping("/guardar")
    public String guardarProducto(@ModelAttribute Producto producto) {
        producto.setActivo(true); // Asegura que el producto nuevo esté activo
        productoService.save(producto);
        return "redirect:/producto";
    }

    // Mostrar formulario para editar producto
    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditarProducto(@PathVariable Integer id, Model model) {
        Producto producto = productoService.findById(id).orElse(new Producto());
        model.addAttribute("producto", producto);
        model.addAttribute("categorias", categoriaService.findAll());
        return "producto_form";
    }

    // Actualizar producto
    @PostMapping("/actualizar")
    public String actualizarProducto(@ModelAttribute Producto producto) {
        productoService.save(producto); // Usamos save para crear o actualizar
        return "redirect:/producto";
    }

    // Eliminación lógica (soft delete)
    @GetMapping("/eliminar/{id}")
    public String eliminarProducto(@PathVariable Integer id) {
        productoService.softDeleteById(id);
        return "redirect:/producto";
    }
}
