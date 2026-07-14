// src/main/resources/static/js/validaciones.js

/**
 * Valida que un campo solo contenga letras y espacios
 */
function validarSoloLetras(input) {
    const valor = input.value;
    const soloLetras = /^[A-Za-zÁÉÍÓÚáéíóúÑñ\s]*$/;
    
    // Limpiar caracteres inválidos en tiempo real
    const valorLimpio = valor.replace(/[^A-Za-zÁÉÍÓÚáéíóúÑñ\s]/g, '');
    
    if (valor !== valorLimpio) {
        input.value = valorLimpio;
        mostrarError(input, 'Solo se permiten letras y espacios.');
        return false;
    }
    
    // Validar que no esté vacío después de limpiar
    if (valorLimpio.trim().length === 0) {
        mostrarError(input, 'Este campo es obligatorio.');
        return false;
    }
    
    ocultarError(input);
    return true;
}

/**
 * Validar que el nombre tenga al menos 2 caracteres
 */
function validarLongitudMinima(input, minimo = 2) {
    const valor = input.value.trim();
    
    if (valor.length > 0 && valor.length < minimo) {
        mostrarError(input, `Debe tener al menos ${minimo} caracteres.`);
        return false;
    }
    
    if (valor.length > 50) {
        mostrarError(input, 'No puede tener más de 50 caracteres.');
        return false;
    }
    
    // Si está vacío, mostrar error obligatorio
    if (valor.length === 0) {
        mostrarError(input, 'Este campo es obligatorio.');
        return false;
    }
    
    ocultarError(input);
    return true;
}

/**
 * Validar nombre completo (nombre y apellido juntos)
 */
function validarNombreCompleto(input) {
    // Primero validar solo letras
    if (!validarSoloLetras(input)) {
        return false;
    }
    
    // Luego validar longitud mínima
    if (!validarLongitudMinima(input, 2)) {
        return false;
    }
    
    return true;
}

/**
 * Mostrar mensaje de error
 */
function mostrarError(input, mensaje) {
    const errorDiv = document.getElementById(input.id + 'Error');
    if (errorDiv) {
        errorDiv.textContent = '❌ ' + mensaje;
        errorDiv.style.display = 'block';
        input.classList.add('is-invalid');
        input.classList.remove('is-valid');
    }
}

/**
 * Ocultar mensaje de error
 */
function ocultarError(input) {
    const errorDiv = document.getElementById(input.id + 'Error');
    if (errorDiv) {
        errorDiv.style.display = 'none';
        input.classList.remove('is-invalid');
        input.classList.add('is-valid');
    }
}

/**
 * ✅ VALIDACIÓN DE CORREO ELECTRÓNICO
 */
function validarEmail(input) {
    const email = input.value.trim();
    
    // Verificar que no esté vacío
    if (email === '') {
        mostrarError(input, 'El correo es obligatorio.');
        return false;
    }
    
    // Verificar que contenga @
    if (!email.includes('@')) {
        mostrarError(input, 'El correo debe contener "@". Ejemplo: usuario@correo.com');
        return false;
    }
    
    // Verificar que tenga algo antes del @
    const partes = email.split('@');
    if (partes[0].trim() === '') {
        mostrarError(input, 'El correo debe tener un nombre antes del "@".');
        return false;
    }
    
    // Verificar que tenga algo después del @
    if (partes.length !== 2 || partes[1].trim() === '') {
        mostrarError(input, 'El correo debe tener un dominio después del "@".');
        return false;
    }
    
    // Verificar que el dominio tenga un punto (ej: .com, .pe)
    const dominio = partes[1];
    if (!dominio.includes('.')) {
        mostrarError(input, 'El dominio debe tener un punto. Ejemplo: @gmail.com');
        return false;
    }
    
    // Verificar que no tenga espacios
    if (email.includes(' ')) {
        mostrarError(input, 'El correo no puede contener espacios.');
        return false;
    }
    
    // Verificar que tenga al menos un carácter después del punto
    const dominioPartes = dominio.split('.');
    if (dominioPartes.length < 2 || dominioPartes[dominioPartes.length - 1].trim() === '') {
        mostrarError(input, 'El dominio debe tener una extensión válida. Ejemplo: .com, .pe');
        return false;
    }
    
    // ✅ Todas las validaciones pasaron
    ocultarError(input);
    return true;
}

/**
 * ✅ Validación completa del correo (para usar en oninput y onblur)
 */
function validarCorreoCompleto(input) {
    // Primero validar formato básico
    if (!validarEmail(input)) {
        return false;
    }
    
    // Validar que no tenga caracteres extraños (opcional)
    const emailLimpio = input.value.trim();
    const regex = /^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\.[a-zA-Z]{2,}$/;
    if (!regex.test(emailLimpio)) {
        mostrarError(input, 'Formato de correo inválido. Ejemplo: usuario@correo.com');
        return false;
    }
    
    return true;
}

/**
 * ✅ Validar formulario completo antes de enviar
 * (ACTUALIZADO para usar validarCorreoCompleto)
 */
function validarFormularioRegistro(event) {
    const nombre = document.getElementById('nombre');
    const apellido = document.getElementById('apellido');
    const email = document.getElementById('email');
    const contrasena = document.getElementById('contrasena');
    const telefono = document.getElementById('telefono');
    const captcha = document.getElementById('captchaRespuesta');
    
    let isValid = true;
    
    // Validar nombre
    if (!validarNombreCompleto(nombre)) {
        isValid = false;
    }
    
    // Validar apellido
    if (!validarNombreCompleto(apellido)) {
        isValid = false;
    }
    
    // ✅ VALIDAR CORREO (USANDO LA NUEVA FUNCIÓN)
    if (!validarCorreoCompleto(email)) {
        isValid = false;
    }
    
    // Validar contraseña
    if (contrasena.value.length < 6) {
        mostrarError(contrasena, 'La contraseña debe tener al menos 6 caracteres.');
        isValid = false;
    } else {
        ocultarError(contrasena);
    }
    
    // Validar teléfono (solo si tiene valor)
    if (telefono.value.trim() !== '') {
        // La validación del teléfono ya está en el script existente
        // Solo verificamos si tiene el estilo de error
        if (telefono.classList.contains('is-invalid')) {
            isValid = false;
        }
    }
    
    // Validar CAPTCHA
    if (captcha.value.trim() === '') {
        mostrarError(captcha, 'Por favor, responde la verificación de seguridad.');
        isValid = false;
    } else {
        ocultarError(captcha);
    }
    
    if (!isValid) {
        event.preventDefault();
        // Mostrar alerta general
        const errorGeneral = document.createElement('div');
        errorGeneral.className = 'alert alert-danger';
        errorGeneral.innerHTML = '<i class="bi bi-exclamation-circle"></i> Por favor, corrige los errores en el formulario.';
        errorGeneral.style.marginTop = '15px';
        errorGeneral.id = 'errorGeneral';
        
        // Eliminar error general anterior si existe
        const oldError = document.getElementById('errorGeneral');
        if (oldError) {
            oldError.remove();
        }
        
        // Insertar antes del botón de submit
        const submitBtn = document.getElementById('submitBtn');
        submitBtn.parentNode.insertBefore(errorGeneral, submitBtn);
        
        // Hacer scroll al primer error
        const firstError = document.querySelector('.is-invalid');
        if (firstError) {
            firstError.focus();
            firstError.scrollIntoView({ behavior: 'smooth', block: 'center' });
        }
        
        return false;
    }
    
    // Eliminar error general si existe
    const oldError = document.getElementById('errorGeneral');
    if (oldError) {
        oldError.remove();
    }
    
    return true;
}