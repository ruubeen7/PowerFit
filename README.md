# PowerFit Center

Aplicación de escritorio en Java para la gestión de un gimnasio. Administra socios, entrenadores, actividades, inscripciones, cuotas, reservas y categorías desde consola.

## Tecnologías

- Java (JDK 17+)
- MySQL con JDBC
- XAMPP

## Estructura del proyecto

```
PowerFitCenter/
│
├── dto/                        # Entidades (DTOs)
│   ├── Persona.java
│   ├── Socio.java
│   ├── Entrenador.java
│   ├── Actividad.java
│   ├── Categoria.java
│   ├── Inscripcion.java
│   ├── Cuota.java
│   └── Reserva.java
│
├── dao/                        # Acceso a datos (DAOs)
│   ├── SocioDAO.java
│   ├── EntrenadorDAO.java
│   ├── ActividadDAO.java
│   ├── InscripcionDAO.java
│   ├── CuotaDAO.java
│   ├── ReservaDAO.java
│   └── CategoriaDAO.java
│
├── controlador/                # Controladores
│   ├── SocioControlador.java
│   ├── EntrenadorControlador.java
│   ├── ActividadControlador.java
│   ├── InscripcionControlador.java
│   ├── CuotaControlador.java
│   ├── ReservaControlador.java
│   └── CategoriaControlador.java
│
├── conexionBD/                 # Conexión a base de datos
│   └── ConexionBD.java
│
├── excepciones/                # Excepciones personalizadas
│   ├── DatoInvalidoException.java
│   ├── EntidadNoEncontradaException.java
│   └── AforoMaximoException.java
│
├── Interfaces/                 # Interfaces
│   └── Gestionable.java
│
└── App.java                    # Vista – Punto de entrada
```

## Puesta en marcha

1. Arrancar MySQL desde XAMPP
2. Importar `powerfit.sql` en la base de datos
3. Compilar y ejecutar `App.java`

## Autor

Rubén Fernández — Proyecto Final 1º DAM
