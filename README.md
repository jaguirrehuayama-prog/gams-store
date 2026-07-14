# GAMS Store - Tienda de Ropa Online

![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.4.5-brightgreen)
![Java](https://img.shields.io/badge/Java-21-orange)
![MySQL](https://img.shields.io/badge/MySQL-8.0-blue)
![Thymeleaf](https://img.shields.io/badge/Thymeleaf-3.1-green)
![Bootstrap](https://img.shields.io/badge/Bootstrap-5.3-purple)
![License](https://img.shields.io/badge/License-MIT-yellow)

Tienda de ropa online con panel de administración, carrito de compras, autenticación y recuperación de contraseña.

---

**Descripción**

GAMS Store es una plataforma de comercio electrónico desarrollada con **Spring Boot** que permite a los usuarios:

- Explorar un catálogo de productos por categorías
- Agregar productos al carrito de compras
- Realizar compras y confirmar pedidos
- Registrarse e iniciar sesión de forma segura
- Recuperar contraseña mediante correo electrónico
- Panel de administración para gestionar productos, categorías y pedidos

---

**Tecnologías Utilizadas**

| Capa | Tecnología | Versión |

| **Backend** | Spring Boot | 3.4.5 |
| **Seguridad** | Spring Security | 6.2.6 |
| **ORM** | Hibernate (JPA) | 6.6.13 |
| **Base de Datos** | MySQL | 8.0 |
| **Frontend** | Thymeleaf, Bootstrap 5 | - |
| **JavaScript** | Vanilla JS | - |
| **Build** | Maven | 3.9+ |

---

**Estructura del Proyecto**
gamsproyecto/
├── src/
│ ├── main/
│ │ ├── java/com/example/gamsproyecto/
│ │ │ ├── config/ # Configuración (Security)
│ │ │ ├── controllers/ # Controladores MVC
│ │ │ ├── entities/ # Entidades JPA
│ │ │ ├── repositories/ # Repositorios JPA
│ │ │ ├── service/ # Servicios (lógica de negocio)
│ │ │ └── utils/ # Utilidades
│ │ └── resources/
│ │ ├── static/ # CSS, JS, Imágenes
│ │ ├── templates/ # Plantillas Thymeleaf
│ │ └── application.properties
│ └── test/
├── sql/ # Scripts SQL
├── pom.xml
└── README.md

text

---

## 🔧 **Instalación y Configuración**

### **1. Clonar el repositorio**
```bash
git clone https://github.com/jaguirrehuayama-prog/gams-store.git
cd gams-store
Para mayor facilidad de reconocimiento de las carpetas se recomienda instalar modificador de iconos en visual code
