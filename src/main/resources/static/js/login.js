document.addEventListener('DOMContentLoaded', () => {
    // Lógica para el formulario de LOGIN
    const loginForm = document.getElementById('loginForm');

    if (loginForm) {
      loginForm.addEventListener('submit', async (e) => {
        e.preventDefault();

        const email = document.getElementById('loginEmail').value;
        const password = document.getElementById('loginPassword').value;

        if (!email || !password) {
            alert('Por favor ingresa tu correo y contraseña.');
            return;
        }

        try {
            const response = await fetch('/api/auth/login', {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/json'
                },
                body: JSON.stringify({ email, contrasena: password }) // Asegúrate de que 'contrasena' coincida con tu backend
            });

            const data = await response.json();

            if (response.ok) {
                alert(data.message || '¡Inicio de sesión exitoso!');
                // Redirigir según el rol si la API lo envía
                if (data.redirect) {
                    window.location.href = data.redirect;
                } else {
                    window.location.href = '/';
                }
            } else {
                alert(data.message || 'Error al iniciar sesión: Credenciales inválidas.');
            }
        } catch (error) {
            console.error('Error en la petición de login:', error);
            alert('Ocurrió un error al intentar iniciar sesión. Por favor, inténtalo de nuevo.');
        }
      });
    }

    // Lógica para el formulario de REGISTRO
    const registerForm = document.getElementById('registerForm');

    if (registerForm) {
        registerForm.addEventListener('submit', async (e) => {
            e.preventDefault();

            const nombre = document.getElementById('registerName').value;
            const apellido = document.getElementById('registerApellido').value;
            const email = document.getElementById('registerEmail').value;
            const contrasena = document.getElementById('registerPassword').value;
            const direccion = document.getElementById('registerDireccion').value;
            const telefono = document.getElementById('registerTelefono').value;
            const rolElement = document.querySelector('input[name="role"]:checked');
            const rol = rolElement ? (rolElement.value === 'true') : false; // Convertir a booleano

            // Validar campos obligatorios
            if (!nombre || !apellido || !email || !contrasena || !direccion || !telefono) {
                alert('Por favor, completa todos los campos obligatorios.');
                return;
            }

            const nuevoUsuario = {
                nombre: nombre,
                apellido: apellido,
                email: email,
                contrasena: contrasena,
                direccion: direccion,
                telefono: telefono,
                rol: rol // Asegúrate de que el nombre del campo coincida con tu entidad Usuario
            };

            try {
                const response = await fetch('/api/auth/register', { // Endpoint de registro
                    method: 'POST',
                    headers: {
                        'Content-Type': 'application/json'
                    },
                    body: JSON.stringify(nuevoUsuario)
                });

                const data = await response.json();

                if (response.ok) {
                    alert(data.message || '¡Registro exitoso! Ya puedes iniciar sesión.');
                    window.location.href = '/login'; // Redirigir al login después del registro
                } else {
                    alert(data.message || 'Error al registrar usuario.');
                }
            } catch (error) {
                console.error('Error en la petición de registro:', error);
                alert('Ocurrió un error al intentar registrarte. Por favor, inténtalo de nuevo.');
            }
        });
    }
});