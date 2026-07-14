// src/main/java/com/example/gamsproyecto/controllers/SimplePasswordResetController.java
package com.example.gamsproyecto.controllers;

import com.example.gamsproyecto.service.SimplePasswordResetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.servlet.http.HttpSession;

@Controller
public class SimplePasswordResetController {

    @Autowired
    private SimplePasswordResetService passwordResetService;

    /**
     * Formulario para ingresar correo
     */
    @GetMapping("/forgot-password")
    public String mostrarFormulario() {
        return "forgot_password";
    }

    /**
     * Verificar correo y mostrar correo parcial
     */
    @PostMapping("/forgot-password")
    public String verificarCorreo(@RequestParam String email,
                                   HttpSession session,
                                   RedirectAttributes redirectAttributes) {
        
        if (email == null || email.isEmpty()) {
            redirectAttributes.addFlashAttribute("errorMessage", 
                "⚠️ Por favor, ingresa tu correo electrónico.");
            return "redirect:/forgot-password";
        }

        // Verificar si el correo existe
        String correoParcial = passwordResetService.verificarCorreoYMostrarParcial(email);
        
        if (correoParcial == null) {
            redirectAttributes.addFlashAttribute("errorMessage", 
                "❌ El correo ingresado no está registrado.");
            return "redirect:/forgot-password";
        }

        // Guardar token en sesión
        String token = java.util.UUID.randomUUID().toString();
        session.setAttribute("resetToken", token);
        session.setAttribute("correoParcial", correoParcial);

        // verificación
        return "redirect:/verify-email";
    }

    /**
     * Mostrar formulario para confirmar correo
     */
    @GetMapping("/verify-email")
    public String mostrarVerificacion(Model model, HttpSession session) {
        String correoParcial = (String) session.getAttribute("correoParcial");
        String token = (String) session.getAttribute("resetToken");
        
        if (correoParcial == null || token == null) {
            return "redirect:/forgot-password";
        }

        model.addAttribute("correoParcial", correoParcial);
        model.addAttribute("token", token);
        
        return "verify_email";
    }

    /**
     * Validar 
     */
    @PostMapping("/verify-email")
    public String confirmarCorreo(@RequestParam String emailCompleto,
                                  @RequestParam String token,
                                  HttpSession session,
                                  RedirectAttributes redirectAttributes) {
        
        if (emailCompleto == null || emailCompleto.isEmpty()) {
            redirectAttributes.addFlashAttribute("errorMessage", 
                "⚠️ Por favor, escribe tu correo completo.");
            return "redirect:/verify-email";
        }

        // Validar que el correo coincida
        boolean isValid = passwordResetService.validarCorreoCompleto(token, emailCompleto);
        
        if (!isValid) {
            redirectAttributes.addFlashAttribute("errorMessage", 
                "❌ El correo no coincide. Intenta nuevamente.");
            return "redirect:/forgot-password";
        }

        // Guardar el correo para el siguiente paso
        session.setAttribute("emailRecuperacion", emailCompleto);
        
        redirectAttributes.addFlashAttribute("successMessage", 
            "✅ Se ha enviado un enlace de recuperación a tu correo.\n" +
            "📧 Revisa tu bandeja de entrada (o spam).");
        
        return "redirect:/login";
    }

    /**
     * Mostrar formulario para nueva contraseña
     */
    @GetMapping("/reset-password")
    public String mostrarReset(@RequestParam String token, Model model) {
        if (!passwordResetService.validarTokenReset(token)) {
            return "redirect:/forgot-password?error=token_invalido";
        }

        model.addAttribute("token", token);
        return "reset_password_simple";
    }

    /**
     * Actualizar contraseña
     */
    @PostMapping("/reset-password")
    public String procesarReset(@RequestParam String token,
                                @RequestParam String newPassword,
                                @RequestParam String confirmPassword,
                                RedirectAttributes redirectAttributes) {
        
        if (!newPassword.equals(confirmPassword)) {
            redirectAttributes.addFlashAttribute("errorMessage", 
                "❌ Las contraseñas no coinciden.");
            return "redirect:/reset-password?token=" + token;
        }

        if (newPassword.length() < 6) {
            redirectAttributes.addFlashAttribute("errorMessage", 
                "❌ La contraseña debe tener al menos 6 caracteres.");
            return "redirect:/reset-password?token=" + token;
        }

        boolean success = passwordResetService.restablecerContrasena(token, newPassword);
        
        if (success) {
            redirectAttributes.addFlashAttribute("successMessage", 
                "✅ ¡Contraseña actualizada exitosamente!\n" +
                "🔑 Ahora puedes iniciar sesión con tu nueva contraseña.");
            return "redirect:/login";
        } else {
            redirectAttributes.addFlashAttribute("errorMessage", 
                "❌ El enlace es inválido o ha expirado.");
            return "redirect:/forgot-password";
        }
    }
}