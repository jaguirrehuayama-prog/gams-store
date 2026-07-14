// src/main/java/com/example/gamsproyecto/service/SimpleCaptchaService.java
package com.example.gamsproyecto.service;

import org.springframework.stereotype.Service;
import jakarta.servlet.http.HttpSession;

import java.util.Random;

@Service
public class SimpleCaptchaService {

    private static final String CAPTCHA_SESSION_KEY = "captcha_result";

    /**
     * Genera un CAPTCHA matemático 
     * @param session La sesión HTTP
     * @return El texto del CAPTCHA 
     */
    public String generarCaptcha(HttpSession session) {
        Random random = new Random();
        int num1 = random.nextInt(10) + 1;  // 1-10
        int num2 = random.nextInt(10) + 1;  // 1-10
        int resultado = num1 + num2;

        // Guardar el resultado en la sesión
        session.setAttribute(CAPTCHA_SESSION_KEY, resultado);

        return num1 + " + " + num2 + " = ?";
    }

    /**
     * Valida el CAPTCHA
     * @param session La sesión HTTP
     * @param respuestaCaptcha La respuesta del usuario
     * @return true si es correcto, false si es incorrecto
     */
    public boolean validarCaptcha(HttpSession session, String respuestaCaptcha) {
        if (respuestaCaptcha == null || respuestaCaptcha.isEmpty()) {
            return false;
        }

        try {
            int respuestaUsuario = Integer.parseInt(respuestaCaptcha);
            Integer resultadoCorrecto = (Integer) session.getAttribute(CAPTCHA_SESSION_KEY);

            if (resultadoCorrecto == null) {
                return false;
            }

            // Limpiar el CAPTCHA después de validarlo
            session.removeAttribute(CAPTCHA_SESSION_KEY);

            return respuestaUsuario == resultadoCorrecto;

        } catch (NumberFormatException e) {
            return false;
        }
    }

    /**
     * Limpia el CAPTCHA de la sesión
     */
    public void limpiarCaptcha(HttpSession session) {
        session.removeAttribute(CAPTCHA_SESSION_KEY);
    }
}