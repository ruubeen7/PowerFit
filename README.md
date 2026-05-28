# PowerFit Center

Aplicación de gestión para un gimnasio desarrollada en Java como proyecto final de 1º DAM. Permite gestionar socios, actividades, entrenadores, inscripciones, cuotas y reservas desde un menú de consola.

## Tecnologías

- Java
- MySQL
- Eclipse IDE
- JDBC (mysql-connector-j)

## Estructura del proyecto

El proyecto sigue el patrón MVC junto con DAO y DTO:

```
PowerFitCenter/
├── model/        # DTOs con los atributos de cada entidad
├── view/         # Menús y submenús de consola
├── controller/   # Lógica de negocio
├── dao/          # Acceso a la base de datos con PreparedStatement
└── db/           # Clase de conexión
```

## Qué tiene implementado

- **MVC + DAO/DTO**: toda la lógica está bien separada por capas.
- **Colecciones**: se usan ArrayList, HashMap, HashSet, TreeSet y LinkedList según lo que pida cada situación.
- **Iteradores**: uso de Iterator para recorrer y eliminar elementos de forma segura.
- **Comparadores**: Comparable y Comparator para ordenar con uno o varios criterios.
- **Programación funcional**: lambdas y streams (filter, map, sorted...).
- **Interfaces y herencia**: al menos una interfaz y herencia para reutilizar código.
- **Excepciones**: try-catch, validaciones y alguna excepción personalizada.
- **JavaDoc**: toda la aplicación está documentada.

## Cómo ejecutarlo

1. Clona el repositorio.
2. Importa el proyecto en Eclipse (`File → Import → Existing Projects into Workspace`).
3. Ejecuta el script SQL que hay en la carpeta `bbdd/` para crear la base de datos.
4. Abre `db/Conexion.java` y pon tus credenciales de MySQL:
   ```java
   private static final String URL  = "jdbc:mysql://localhost:3306/powerfit";
   private static final String USER = "tu_usuario";
   private static final String PASS = "tu_contraseña";
   ```
5. Añade el conector JDBC al Build Path y ejecuta `Main.java`.