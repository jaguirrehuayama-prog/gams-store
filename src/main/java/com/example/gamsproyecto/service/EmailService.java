// src/main/java/com/example/gamsproyecto/service/EmailService.java
package com.example.gamsproyecto.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    @Value("${spring.mail.username}")
    private String fromEmail;

    @Value("${app.base.url}")
    private String appBaseUrl;

    /**
     *recuperación de contraseña
     */
    public void enviarCorreoRecuperacion(String email, String nombre, String token) {
        String resetUrl = appBaseUrl + "/reset-password?token=" + token;
        
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(fromEmail);
        message.setTo(email);
        message.setSubject("🔐 GAMS Store - Recuperación de Contraseña");
        message.setText(
            "Hola " + nombre + ",\n\n" +
            "Has solicitado restablecer tu contraseña en GAMS Store.\n\n" +
            "📌 Para crear una nueva contraseña, haz clic en el siguiente enlace:\n" +
            resetUrl + "\n\n" +
            "⏰ Este enlace es válido por 24 horas.\n\n" +
            "🔒 Si no solicitaste este cambio, ignora este correo.\n\n" +
            "¡Gracias por confiar en GAMS Store!\n" +
            "El equipo de GAMS"
        );
        
        try {
            mailSender.send(message);
            System.out.println("✅ Correo enviado a: " + email);
        } catch (Exception e) {
            System.err.println("❌ Error al enviar correo: " + e.getMessage());
            throw new RuntimeException("Error al enviar correo: " + e.getMessage());
        }
    }

    /**
     * Confirmación de cambio de contraseña
     */
    public void enviarCorreoConfirmacion(String email, String nombre) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(fromEmail);
        message.setTo(email);
        message.setSubject("✅ GAMS Store - Contraseña Actualizada");
        message.setText(
            "Hola " + nombre + ",\n\n" +
            "Tu contraseña ha sido actualizada exitosamente.\n\n" +
            "Si no realizaste este cambio, por favor contacta con nosotros.\n\n" +
            "¡Gracias por confiar en GAMS Store!\n" +
            "El equipo de GAMS"
        );
        
        try {
            mailSender.send(message);
            System.out.println("✅ Correo de confirmación enviado a: " + email);
        } catch (Exception e) {
            System.err.println("❌ Error al enviar correo de confirmación: " + e.getMessage());
        }
    }
}
