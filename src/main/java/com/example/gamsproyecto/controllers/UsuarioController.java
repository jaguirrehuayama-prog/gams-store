// src/main/java/com/example/gamsproyecto/controllers/UsuarioController.java
package com.example.gamsproyecto.controllers;

import com.example.gamsproyecto.entities.Usuario;
import com.example.gamsproyecto.repositories.UsuarioRepository;
import com.example.gamsproyecto.service.SimpleCaptchaService;
import com.example.gamsproyecto.utils.HashUtils;
import com.example.gamsproyecto.utils.PeruPhoneValidator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import jakarta.servlet.http.HttpSession;

import java.time.LocalDateTime;

@Controller
public class UsuarioController {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private SimpleCaptchaService captchaService;

    @GetMapping("/registro")
    public String mostrarRegistroPublico(Model model, HttpSession session) {
        if (!model.containsAttribute("usuario")) {
            model.addAttribute("usuario", new Usuario());
        }
        
        String captcha = captchaService.generarCaptcha(session);
        model.addAttribute("captcha", captcha);
        
        return "registro";
    }

    @PostMapping("/register")
    public String registrarPublico(
            @ModelAttribute Usuario usuario,
            @RequestParam(value = "captchaRespuesta", required = false) String captchaRespuesta,
            HttpSession session,
            RedirectAttributes redirectAttributes) {

        try {
            // Validar CAPTCHA
            if (captchaRespuesta == null || captchaRespuesta.isEmpty()) {
                redirectAttributes.addFlashAttribute("errorMessage", 
                    "⚠️ Por favor, responde la pregunta de verificación.");
                redirectAttributes.addFlashAttribute("usuario", usuario);
                return "redirect:/registro";
            }

            boolean isCaptchaValid = captchaService.validarCaptcha(session, captchaRespuesta);
            
            if (!isCaptchaValid) {
                redirectAttributes.addFlashAttribute("errorMessage", 
                    "❌ Respuesta incorrecta. Por favor, intenta de nuevo.");
                redirectAttributes.addFlashAttribute("usuario", usuario);
                return "redirect:/registro";
            }

            // Verificar email duplicado
            if (usuarioRepository.findByEmail(usuario.getEmail()).isPresent()) {
                redirectAttributes.addFlashAttribute("errorMessage", 
                    "❌ El correo '" + usuario.getEmail() + "' ya está registrado.");
                redirectAttributes.addFlashAttribute("usuario", usuario);
                return "redirect:/registro";
            }

            // Validar contraseña
            if (usuario.getContrasena() == null || usuario.getContrasena().length() < 6) {
                redirectAttributes.addFlashAttribute("errorMessage", 
                    "❌ La contraseña debe tener al menos 6 caracteres.");
                redirectAttributes.addFlashAttribute("usuario", usuario);
                return "redirect:/registro";
            }

            // VALIDAR TELÉFONO
            String telefono = usuario.getTelefono();
            
            // Verificar que el teléfono no esté vacío
            if (telefono == null || telefono.trim().isEmpty()) {
                redirectAttributes.addFlashAttribute("errorMessage", 
                    "⚠️ Por favor, ingresa tu número de teléfono.");
                redirectAttributes.addFlashAttribute("usuario", usuario);
                return "redirect:/registro";
            }

            // Validar formato de teléfono peruano (9 dígitos y comienza con 9)
            if (!PeruPhoneValidator.isValidPeruPhone(telefono)) {
                // Obtener mensaje de error descriptivo
                String errorMessage = PeruPhoneValidator.getErrorMessage(telefono);
                redirectAttributes.addFlashAttribute("errorMessage", errorMessage);
                redirectAttributes.addFlashAttribute("usuario", usuario);
                return "redirect:/registro";
            }

            // Limpiar el teléfono (eliminar espacios, guiones, etc.)
            String telefonoLimpio = PeruPhoneValidator.limpiarTelefono(telefono);
            usuario.setTelefono(telefonoLimpio);

            // Encriptar contraseña
            usuario.setContrasena(HashUtils.md5(usuario.getContrasena()));
            
            // Configurar datos del usuario
            if (usuario.getFechaRegistro() == null) {
                usuario.setFechaRegistro(LocalDateTime.now());
            }
            
            if (usuario.getRol() == null) {
                usuario.setRol(false);
            }

            // Guardar usuario
            usuarioRepository.save(usuario);

            // Mensaje de éxito
            redirectAttributes.addFlashAttribute("successMessage", 
                "✅ ¡Registro exitoso! Bienvenido/a " + usuario.getNombre() + 
                ". Ahora puedes iniciar sesión.");
            
            return "redirect:/login";

        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", 
                "❌ Error al registrarte: " + e.getMessage());
            redirectAttributes.addFlashAttribute("usuario", usuario);
            return "redirect:/registro";
        }
    }
}