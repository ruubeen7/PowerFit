package controlador;

import dao.CategoriaDAO;
import dto.Categoria;
import java.util.List;

/**
 * Controlador para la gestión de categorías de actividades deportivas.
 * <p>
 * Hace de puente entre el menú (App) y el DAO
 * ({@link CategoriaDAO}). No compruebo si la categoría existe
 * antes de borrarla porque si el ID no existe MySQL simplemente
 * no borra nada y no pasa nada.
 * </p>
 *
 * @author Rubén Fernández
 * @version 1.0
 */
public class CategoriaControlador {

    // El DAO es quien se conecta a MySQL.
    private CategoriaDAO categoriaDAO = new CategoriaDAO();

    /**
     * Registra una nueva categoría en la base de datos.
     * <p>
     * Crea el objeto con ID = 0; MySQL asignará el valor real
     * mediante AUTO_INCREMENT.
     * </p>
     *
     * @param nombre nombre de la nueva categoría (ej. "cardio", "fuerza")
     */
    public void registrar(String nombre) {
        categoriaDAO.insertar(new Categoria(0, nombre));
    }

    /**
     * Lista todas las categorías registradas en la base de datos.
     */

    // Pide la lista al DAO y la imprime; si está vacía avisa al usuario
    public void listar() {
        List<Categoria> lista = categoriaDAO.listarTodos();
        if (lista.isEmpty()) System.out.println("No hay categorías.");
        else lista.forEach(System.out::println);
    }

    /**
     * Elimina una categoría por su identificador.
     * <p>
     * No se realiza comprobación previa de existencia: si el ID no existe,
     * MySQL no borra nada y el programa continúa con normalidad. El
     * {@code ON DELETE SET NULL} de la BD deja las actividades de esta
     * categoría intactas, poniendo su {@code id_categoria} a NULL.
     * </p>
     *
     * @param id identificador de la categoría a eliminar
     */
    public void eliminar(int id) {
        categoriaDAO.eliminar(id);
    }

    /**
     * @return lista con todas las categorías registradas
     */
    // Devuelve la lista completa para que App.java pueda mostrar las categorías disponibles al crear o modificar una actividad
    // (es el mismo método que listar() pero devuelve la lista en vez de imprimirla)
    public List<Categoria> obtenerTodos() {
        return categoriaDAO.listarTodos();
    }
}
