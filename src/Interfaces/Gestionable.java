package Interfaces;

import java.util.List;

/**
 * Interfaz genérica que implementan algunos DAO del proyecto.
 * <p>
 * Define las tres operaciones básicas (insertar, listar y eliminar)facilitando el polimorfismo.
 * </p>
 *
 * @param <T> tipo de entidad gestionada (Socio, Actividad, Entrenador, etc.)
 *
 * @author Rubén Fernández
 * @version 1.0
 */
// Interfaz que deben implementar algunos de los DAO del proyecto
// Define las operaciones básicas que tiene cualquier entidad
public interface Gestionable<T> {

    /**
     * Inserta un nuevo objeto en la base de datos.
     *
     * @param objeto instancia del objeto a insertar
     */
    void insertar(T objeto);

    /**
     * Recupera todos los registros de la entidad desde la base de datos.
     *
     * @return lista con todos los objetos almacenados; vacía si no hay ninguno
     */
    List<T> listarTodos();

    /**
     * Elimina el registro con el identificador indicado de la base de datos.
     *
     * @param id identificador del registro a eliminar
     */
    void eliminar(int id);
}
