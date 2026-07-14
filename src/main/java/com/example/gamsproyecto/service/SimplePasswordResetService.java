// src/main/java/com/example/gamsproyecto/service/SimplePasswordResetService.java
package com.example.gamsproyecto.service;

import com.example.gamsproyecto.entities.Usuario;
import com.example.gamsproyecto.repositories.UsuarioRepository;
import com.example.gamsproyecto.utils.HashUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

@Service
public class SimplePasswordResetService {  // "SimplePasswordReset"

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private EmailService emailService;

    private Map<String, TokenData> tokens = new HashMap<>();

    public String verificarCorreoYMostrarParcial(String email) {
        if (email == null || email.isEmpty()) {
            return null;
        }

        Optional<Usuario> usuarioOpt = usuarioRepository.findByEmail(email);
        
        if (usuarioOpt.isEmpty()) {
            return null;
        }

        String token = UUID.randomUUID().toString();
        tokens.put(token, new TokenData(email, LocalDateTime.now().plusMinutes(15)));

        return ocultarCorreo(email);
    }

    public String ocultarCorreo(String email) {
        if (email == null || email.isEmpty()) {
            return "";
        }

        String[] partes = email.split("@");
        String nombre = partes[0];
        String dominio = partes[1];

        String nombreOculto = nombre.substring(0, 1) + "***";
        
        String[] dominioPartes = dominio.split("\\.");
        String dominioNombre = dominioPartes[0];
        String extension = dominioPartes.length > 1 ? dominioPartes[1] : "";
        
        String dominioOculto = dominioNombre.substring(0, 1) + "***";
        String extensionOculta = extension.isEmpty() ? "" : "." + extension;

        return nombreOculto + "@" + dominioOculto + extensionOculta;
    }

    public boolean validarCorreoCompleto(String token, String emailCompleto) {
        if (token == null || emailCompleto == null) {
            return false;
        }

        TokenData tokenData = tokens.get(token);
        
        if (tokenData == null) {
            return false;
        }

        if (tokenData.expiracion.isBefore(LocalDateTime.now())) {
            tokens.remove(token);
            return false;
        }

        boolean coincide = tokenData.email.equalsIgnoreCase(emailCompleto);
        
        if (coincide) {
            enviarCorreoRecuperacion(emailCompleto, token);
        }

        return coincide;
    }

    private void enviarCorreoRecuperacion(String email, String token) {
        Optional<Usuario> usuarioOpt = usuarioRepository.findByEmail(email);
        
        if (usuarioOpt.isEmpty()) {
            return;
        }

        Usuario usuario = usuarioOpt.get();
        
        String resetToken = UUID.randomUUID().toString();
        tokens.put("reset_" + resetToken, new TokenData(email, LocalDateTime.now().plusHours(24)));

        emailService.enviarCorreoRecuperacion(email, usuario.getNombre(), resetToken);
    }

    public boolean validarTokenReset(String token) {
        TokenData tokenData = tokens.get("reset_" + token);
        
        if (tokenData == null) {
            return false;
        }

        if (tokenData.expiracion.isBefore(LocalDateTime.now())) {
            tokens.remove("reset_" + token);
            return false;
        }

        return true;
    }

    public String getEmailByResetToken(String token) {
        TokenData tokenData = tokens.get("reset_" + token);
        
        if (tokenData == null) {
            return null;
        }

        return tokenData.email;
    }

    public boolean restablecerContrasena(String token, String nuevaContrasena) {
        String email = getEmailByResetToken(token);
        
        if (email == null) {
            return false;
        }

        Optional<Usuario> usuarioOpt = usuarioRepository.findByEmail(email);
        
        if (usuarioOpt.isEmpty()) {
            return false;
        }

        Usuario usuario = usuarioOpt.get();
        usuario.setContrasena(HashUtils.md5(nuevaContrasena));
        usuarioRepository.save(usuario);

        tokens.remove("reset_" + token);

        emailService.enviarCorreoConfirmacion(email, usuario.getNombre());

        return true;
    }

    private static class TokenData {
        String email;
        LocalDateTime expiracion;

        TokenData(String email, LocalDateTime expiracion) {
            this.email = email;
            this.expiracion = expiracion;
        }
    }
}