package controlador;

import dao.ActividadDAO;
import dto.Actividad;
import excepciones.EntidadNoEncontradaException;

import java.util.HashSet;
import java.util.List;

public class ActividadControlador {
    // El DAO es quien se conecta a MySQL.
    private ActividadDAO actividadDAO = new ActividadDAO();
    // Recibe todos los datos y crea un objeto Actividad con ID = 0 (el 0 es un ID temporal, ya que MySQL le asignará el real con AUTO_INCREMENT)
    public void registrar(String nombre, String horario, int duracion, int aforo,  String nivel, double precio,
                          String categoria, int idEntrenador, int idCategoria) {
        actividadDAO.insertar(new Actividad(0, nombre, horario, duracion, aforo,
                nivel, precio, categoria,idEntrenador, idCategoria));
    }
    // Esta función lista todas las actividades ordenadas alfabéticamente
    // .sorted() utiliza una lambda que compara dos nombres con compareTo
    // .forEach(System.out::println) imprime cada actividad usando su toString()
    public void listar() {
        actividadDAO.listarTodos().stream()
                .sorted((a, b) -> a.getNombre().compareTo(b.getNombre()))
                .forEach(System.out::println);
    }
    // LLama directamente al DAO, que hace un SELECT WHERE categoria = "x", luego si no hay actividades que coincidan con
    //esa categoria imprime un mensaje diciendo que no hay actividades, y si las hay, las imprime.
    public void buscarPorCategoria(String categoria) {
        List<Actividad> lista = actividadDAO.listarPorCategoria(categoria);
        if (lista.isEmpty()) System.out.println("No hay actividades en esa categoría.");
        else lista.forEach(System.out::println);
    }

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
    // Igual que en modificar, primero comprobamos si la actividad existe, si no existe lanzamos un error y si existe la eliminamos llamando al DAO.
    public void eliminar(int id) {
        try {
            if (actividadDAO.listarTodos().stream().noneMatch(a -> a.getId() == id))
                throw new EntidadNoEncontradaException("No existe ninguna actividad con ID " + id);
            actividadDAO.eliminar(id);
        } catch (EntidadNoEncontradaException e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }
    // Actividad.porPrecio ordena de menor a mayor precio
    // lista.sort() ordena la lista en el sitio (modifica la propia lista, no crea una nueva)
    public void ordenarPorPrecio() {
        List<Actividad> lista = actividadDAO.listarTodos();
        lista.sort(Actividad.porPrecio); // Comparator definido en la clase Actividad
        lista.forEach(System.out::println);
    }
    // Igual que el anterior, pero este método ordena el aforo de mayor a menor.
    public void ordenarPorAforo() {
        List<Actividad> lista = actividadDAO.listarTodos();
        lista.sort(Actividad.porAforo); // Comparator definido en Actividad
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
    // Devuelve todas las actividades para que otros controladores puedan usarlas
    // sin llamar al DAO directamente y respetar la arquitectura por capas
    public List<Actividad> obtenerTodos() {
        return actividadDAO.listarTodos();
    }
    // Le pregunta al DAO cuánta gente hay inscrita en una actividad
    // lo usa InscripcionControlador para saber si quedan plazas
    public int contarInscritos(int idActividad) {
        return actividadDAO.contarInscritos(idActividad);
    }
}