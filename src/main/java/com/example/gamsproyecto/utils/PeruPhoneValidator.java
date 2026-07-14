// src/main/java/com/example/gamsproyecto/utils/PeruPhoneValidator.java
package com.example.gamsproyecto.utils;

public class PeruPhoneValidator {

    /**
     * número de teléfono
     * @param telefono  validar
     * @return true si es válido, false si no
     */
    public static boolean isValidPeruPhone(String telefono) {
        if (telefono == null || telefono.trim().isEmpty()) {
            return false;
        }

        // Eliminar espacios, guiones y otros caracteres no numéricos
        String telefonoLimpio = telefono.replaceAll("[^0-9]", "");

        // 9 dígitos
        if (telefonoLimpio.length() != 9) {
            return false;
        }

        // DEBE COMENZAR CON 9
        if (!telefonoLimpio.startsWith("9")) {
            return false;
        }

        return true;
    }

    /**
     * Limpia el número de teléfono (elimina espacios, guiones, etc.)
     * @param telefono El número a limpiar
     * @return El número limpio (solo dígitos)
     */
    public static String limpiarTelefono(String telefono) {
        if (telefono == null) {
            return "";
        }
        return telefono.replaceAll("[^0-9]", "");
    }

    /**
     * Formatea el número de teléfono para mostrarlo bonito
     * @param telefono El número a formatear
     * @return Número formateado (ej: 987 456 123)
     */
    public static String formatearTelefono(String telefono) {
        String limpio = limpiarTelefono(telefono);
        if (limpio.length() != 9) {
            return telefono;
        }
        return limpio.substring(0, 3) + " " + 
               limpio.substring(3, 6) + " " + 
               limpio.substring(6, 9);
    }

    /**
     * Obtiene el mensaje de error según el problema
     * @param telefono El número a validar
     * @return Mensaje de error descriptivo
     */
    public static String getErrorMessage(String telefono) {
        if (telefono == null || telefono.trim().isEmpty()) {
            return "⚠️ Por favor, ingresa tu número de teléfono.";
        }

        String telefonoLimpio = telefono.replaceAll("[^0-9]", "");
        int digitos = telefonoLimpio.length();

        if (digitos == 0) {
            return "⚠️ Por favor, ingresa tu número de teléfono.";
        }

        if (digitos < 9) {
            return "❌ El número debe tener exactamente 9 dígitos. Tienes " + digitos + " dígitos. (Ej: 987456123)";
        }

        if (digitos > 9) {
            return "❌ El número debe tener exactamente 9 dígitos. Tienes " + digitos + " dígitos. (Ej: 987456123)";
        }

        if (!telefonoLimpio.startsWith("9")) {
            return "❌ El número debe comenzar con el dígito 9 (teléfono peruano). Ej: 987456123";
        }

        return "Número válido";
    }
}