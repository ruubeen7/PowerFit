package controlador;

import dao.ActividadDAO;
import dto.Actividad;
import excepciones.EntidadNoEncontradaException;

import java.util.HashSet;
import java.util.List;

/**
 * Controlador para la gestión de actividades deportivas del gimnasio.
 * <p>
 * Se encarga de hacer de puente entre el menú (App) y el DAO
 * ({@link ActividadDAO}), aquí es donde se comprueba si una actividad
 * existe antes de modificarla o eliminarla, y se decide qué
 * colección o comparador usar en cada caso.
 * </p>
 *
 * @author Rubén Fernández
 * @version 1.0
 */
public class ActividadControlador {

    // El DAO es quien se conecta a MySQL.
    private ActividadDAO actividadDAO = new ActividadDAO();

    /**
     * Registra una nueva actividad deportiva en la base de datos.
     * @param nombre       nombre de la actividad
     * @param horario      descripción del horario (ej. "Lunes y Miércoles 09:00")
     * @param duracion     duración de la sesión en minutos
     * @param aforo        número máximo de plazas
     * @param nivel        nivel de dificultad (Principiante, Medio, Avanzado)
     * @param precio       precio mensual o por sesión en euros
     * @param categoria    nombre de la categoría (ej. "cardio", "fuerza")
     * @param idEntrenador identificador del entrenador responsable
     * @param idCategoria  identificador de la categoría en la tabla {@code categorias}
     */
    // Recibe todos los datos y crea un objeto Actividad con ID = 0 (el 0 es un ID temporal, ya que MySQL le asignará el real con AUTO_INCREMENT)
    public void registrar(String nombre, String horario, int duracion, int aforo,  String nivel, double precio,
                          String categoria, int idEntrenador, int idCategoria) {
        actividadDAO.insertar(new Actividad(0, nombre, horario, duracion, aforo,
                nivel, precio, categoria,idEntrenador, idCategoria));
    }

    /**
     * Lista todas las actividades ordenadas alfabéticamente por nombre.
     * <p>
     * Usa {@code .sorted()} con una lambda que compara los nombres mediante
     * {@code compareTo}, y {@code .forEach(System.out::println)} para imprimir
     * cada actividad usando su {@code toString()}.
     * </p>
     */
    public void listar() {
        actividadDAO.listarTodos().stream()
                .sorted((a, b) -> a.getNombre().compareTo(b.getNombre()))
                .forEach(System.out::println);
    }

    /**
     * Muestra las actividades que pertenecen a una categoría concreta.
     * <p>
     * Llama al DAO para que ejecute un {@code SELECT WHERE categoria = ?}.
     * Si no hay resultados, informa al usuario.
     * </p>
     *
     * @param categoria nombre de la categoría a filtrar
     */
    public void buscarPorCategoria(String categoria) {
        List<Actividad> lista = actividadDAO.listarPorCategoria(categoria);
        if (lista.isEmpty()) System.out.println("No hay actividades en esa categoría.");
        else lista.forEach(System.out::println);
    }

    /**
     * Actualiza los datos de una actividad existente.
     *
     * @param id           identificador de la actividad a modificar
     * @param horario      nuevo horario
     * @param precio       nuevo precio
     * @param aforo        nuevo aforo máximo
     * @param nivel        nuevo nivel de dificultad
     * @param idEntrenador nuevo entrenador responsable
     * @param idCategoria  nuevo identificador de categoría
     * @param categoria    nuevo nombre de categoría
     */
    public void modificar(int id, String horario, double precio, int aforo,
                          String nivel, int idEntrenador, int idCategoria,
                          String categoria) {
        // Antes de modificar comprueba que la actividad existe
        // .stream().noneMatch() devuelve true si ningún elemento cumple la condición
        // Si ninguno tiene ese ID, la actividad no existe, lanzamos la excepción
        try {
            if (actividadDAO.listarTodos().stream().noneMatch(a -> a.getId() == id))
                throw new EntidadNoEncontradaException("No existe ninguna actividad con ID " + id);
            actividadDAO.actualizar(new Actividad(id, "", horario, 0, aforo,
                    nivel, precio, categoria,
                    idEntrenador, idCategoria));
        } catch (EntidadNoEncontradaException e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }

    /**
     * Elimina una actividad de la base de datos.
     * <p>
     * Comprueba primero que la actividad existe antes de llamar al DAO.
     * El {@code ON DELETE CASCADE} de la BD borra automáticamente las
     * inscripciones y reservas asociadas.
     * </p>
     *
     * @param id identificador de la actividad a eliminar
     */
    public void eliminar(int id) {
        try {
            if (actividadDAO.listarTodos().stream().noneMatch(a -> a.getId() == id))
                throw new EntidadNoEncontradaException("No existe ninguna actividad con ID " + id);
            actividadDAO.eliminar(id);
        } catch (EntidadNoEncontradaException e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }

    /**
     * Lista todas las actividades ordenadas de menor a mayor precio.
     * <p>
     * Usa el {@link java.util.Comparator} estático {@code Actividad.porPrecio}
     * definido en la propia clase {@link Actividad}, que ordena la lista
     * en el sitio (modifica la propia lista, no crea una nueva).
     * </p>
     */
    public void ordenarPorPrecio() {
        List<Actividad> lista = actividadDAO.listarTodos();
        lista.sort(Actividad.porPrecio); // Comparator definido en la clase Actividad
        lista.forEach(System.out::println);
    }

    /**
     * Lista todas las actividades ordenadas de mayor a menor aforo máximo.
     * <p>
     * Usa el {@link java.util.Comparator} estático {@code Actividad.porAforo}
     * definido en la clase {@link Actividad}.
     * </p>
     */
    public void ordenarPorAforo() {
        List<Actividad> lista = actividadDAO.listarTodos();
        lista.sort(Actividad.porAforo);
        lista.forEach(System.out::println);
    }



    // Uso hashset porque es una colección que no admite duplicados
    // El resultado es un listado sin repeticiones de todas las categorías que tienen al menos una actividad
    public void verCategoriasEnUso() {
        HashSet<String> enUso = new HashSet<>();
        // Trae todas las actividades y por cada una intenta meter su categoría en el HashSet.
        actividadDAO.listarTodos().forEach(a -> enUso.add(a.getCategoria()));
        // Si no hay categorias en uso lo imprimimos por pantalla
        if (enUso.isEmpty()){
            System.out.println("No hay actividades registradas.");
        }
        // Si hay categorías, las imprime una por una. La c es cada String del HashSet, igual que la a era cada actividad antes.
        else { System.out.println("Categorías en uso:");
            enUso.forEach(c -> System.out.println("  - " + c)); }
    }

    /**
     * Devuelve la lista completa de actividades para uso de otros módulos.
     * <p>
     * Permite que la vista u otros controladores accedan a las actividades
     * sin llamar al DAO directamente, respetando la arquitectura por capas.
     * </p>
     *
     * @return lista con todas las actividades registradas
     */
    public List<Actividad> obtenerTodos() {
        return actividadDAO.listarTodos();
    }

    /**
     * Devuelve el número de socios inscritos en una actividad concreta.
     * <p>
     * Utilizado por {@link InscripcionControlador} para verificar si
     * quedan plazas disponibles antes de registrar una nueva inscripción.
     * </p>
     *
     * @param idActividad identificador de la actividad
     * @return número de inscripciones activas para esa actividad
     */
    public int contarInscritos(int idActividad) {
        return actividadDAO.contarInscritos(idActividad);
    }
}
