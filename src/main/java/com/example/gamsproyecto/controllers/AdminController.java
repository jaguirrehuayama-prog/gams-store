// src/main/java/com/example/gamsproyecto/controllers/AdminController.java
package com.example.gamsproyecto.controllers;

import com.example.gamsproyecto.entities.Categoria;
import com.example.gamsproyecto.entities.Producto;
import com.example.gamsproyecto.entities.Usuario;
import com.example.gamsproyecto.repositories.UsuarioRepository;
import com.example.gamsproyecto.service.CategoriaService;
import com.example.gamsproyecto.service.PedidoService;
import com.example.gamsproyecto.service.ProductoService;
import com.example.gamsproyecto.service.UsuarioService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.security.Principal;
import java.time.LocalDateTime;

@Controller
public class AdminController {

    private final ProductoService productoService;
    private final UsuarioRepository usuarioRepository;
    private final CategoriaService categoriaService;
    private final PedidoService pedidoService;

    // Inyección por constructor
    public AdminController(
            ProductoService productoService,
            UsuarioService usuarioService,
            UsuarioRepository usuarioRepository,
            CategoriaService categoriaService,
            PedidoService pedidoService) {
        this.productoService = productoService;
        this.usuarioRepository = usuarioRepository;
        this.categoriaService = categoriaService;
        this.pedidoService = pedidoService;
    }

    // ============================================================
    // PANEL PRINCIPAL
    // ============================================================
    @GetMapping("/admin")
    public String showAdminPage(Model model, Principal principal) {
        model.addAttribute("adminName", principal != null ? principal.getName() : "Administrador");
        model.addAttribute("productos", productoService.findAll());
        model.addAttribute("categorias", categoriaService.findAll());
        model.addAttribute("pedidos", pedidoService.findAll());
        return "admin";
    }

    // ============================================================
    // GESTIÓN DE USUARIOS
    // ============================================================
    @GetMapping("/admin/usuario/nuevo")
    public String showUserForm(Model model) {
        model.addAttribute("usuario", new Usuario());
        return "user_form";
    }

    @PostMapping("/admin/usuario/guardar")
    public String saveUser(@ModelAttribute Usuario usuario, RedirectAttributes redirectAttributes) {
        try {
            if (usuario.getEmail() != null && usuarioRepository.findByEmail(usuario.getEmail()).isPresent()) {
                redirectAttributes.addFlashAttribute("errorMessage", "❌ El correo ya está registrado.");
                return "redirect:/admin/usuario/nuevo";
            }

            if (usuario.getFechaRegistro() == null) {
                usuario.setFechaRegistro(LocalDateTime.now());
            }

            if (usuario.getRol() == null) {
                usuario.setRol(false);
            }

            usuarioRepository.save(usuario);
            redirectAttributes.addFlashAttribute("successMessage", "✅ Usuario guardado exitosamente.");
            return "redirect:/admin";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "❌ Error al guardar el usuario: " + e.getMessage());
            return "redirect:/admin/usuario/nuevo";
        }
    }

    @GetMapping("/admin/usuario/eliminar/{id}")
    public String deleteUser(@PathVariable Integer id, RedirectAttributes redirectAttributes) {
        try {
            usuarioRepository.deleteById(id);
            redirectAttributes.addFlashAttribute("successMessage", "✅ Usuario eliminado exitosamente.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "❌ Error al eliminar usuario: " + e.getMessage());
        }
        return "redirect:/admin";
    }

    // ============================================================
    // GESTIÓN DE PRODUCTOS
    // ============================================================
    
    @GetMapping("/admin/producto/nuevo")
    public String showProductoForm(Model model) {
        model.addAttribute("producto", new Producto());
        model.addAttribute("categorias", categoriaService.findAll());
        return "producto_form";
    }

    @PostMapping("/admin/producto/guardar")
    public String saveProducto(@ModelAttribute Producto producto, RedirectAttributes redirectAttributes) {
        try {
            producto.setFechaCreacion(LocalDateTime.now());
            producto.setActivo(true);
            productoService.save(producto);
            redirectAttributes.addFlashAttribute("successMessage", "✅ Producto guardado exitosamente.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "❌ Error al guardar producto: " + e.getMessage());
        }
        return "redirect:/admin";
    }

    @GetMapping("/admin/producto/editar/{id}")
    public String showEditProductoForm(@PathVariable Integer id, Model model) {
        Producto producto = productoService.findById(id).orElse(new Producto());
        model.addAttribute("producto", producto);
        model.addAttribute("categorias", categoriaService.findAll());
        return "producto_form";
    }

    // ACTUALIZAR PRODUCTO 
    @PostMapping("/admin/producto/actualizar")
    public String updateProducto(@ModelAttribute Producto producto, 
                                 RedirectAttributes redirectAttributes) {
        try {
            // Obtener el producto existente
            Producto productoExistente = productoService.findById(producto.getId()).orElse(null);
            
            if (productoExistente != null) {
                // Preservar fecha_creacion
                producto.setFechaCreacion(productoExistente.getFechaCreacion());
            } else {
                producto.setFechaCreacion(LocalDateTime.now());
            }
            
            productoService.save(producto);
            redirectAttributes.addFlashAttribute("successMessage", "✅ Producto actualizado exitosamente.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "❌ Error al actualizar producto: " + e.getMessage());
        }
        return "redirect:/admin";
    }

    @GetMapping("/admin/producto/eliminar/{id}")
    public String deleteProducto(@PathVariable Integer id, RedirectAttributes redirectAttributes) {
        try {
            productoService.softDeleteById(id);
            redirectAttributes.addFlashAttribute("successMessage", "✅ Producto eliminado exitosamente.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "❌ Error al eliminar producto: " + e.getMessage());
        }
        return "redirect:/admin";
    }

    // ============================================================
    // GESTIÓN DE CATEGORÍAS
    // ============================================================
    
    @GetMapping("/admin/categoria/nuevo")
    public String showCategoriaForm(Model model) {
        model.addAttribute("categoria", new Categoria());
        return "categoria_form";
    }

    @PostMapping("/admin/categoria/guardar")
    public String saveCategoria(@ModelAttribute Categoria categoria, RedirectAttributes redirectAttributes) {
        try {
            categoriaService.save(categoria);
            redirectAttributes.addFlashAttribute("successMessage", "✅ Categoría guardada exitosamente.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "❌ Error al guardar categoría: " + e.getMessage());
        }
        return "redirect:/admin";
    }

    @PostMapping("/admin/categoria/actualizar")
    public String updateCategoria(@ModelAttribute Categoria categoria, RedirectAttributes redirectAttributes) {
        try {
            categoriaService.save(categoria);
            redirectAttributes.addFlashAttribute("successMessage", "✅ Categoría actualizada exitosamente.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "❌ Error al actualizar categoría: " + e.getMessage());
        }
        return "redirect:/admin";
    }

    @GetMapping("/admin/categoria/editar/{id}")
    public String showEditCategoriaForm(@PathVariable Integer id, Model model) {
        Categoria categoria = categoriaService.findById(id).orElse(new Categoria());
        model.addAttribute("categoria", categoria);
        return "categoria_form";
    }

    @GetMapping("/admin/categoria/eliminar/{id}")
    public String deleteCategoria(@PathVariable Integer id, RedirectAttributes redirectAttributes) {
        try {
            categoriaService.deleteById(id);
            redirectAttributes.addFlashAttribute("successMessage", "✅ Categoría eliminada exitosamente.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "❌ Error al eliminar categoría: " + e.getMessage());
        }
        return "redirect:/admin";
    }
}