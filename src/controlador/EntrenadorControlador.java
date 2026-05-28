package controlador;

import dao.EntrenadorDAO;
import dto.Entrenador;
import excepciones.EntidadNoEncontradaException;
import java.util.List;
import java.util.TreeSet;

/**
 * Controlador para la gestión de entrenadores del gimnasio PowerFit Center.
 * <p>
 * Actúa como intermediario entre la vista y el DAO
 * ({@link EntrenadorDAO}). Aplica validaciones de existencia y utiliza
 * un {@link TreeSet} para presentar los entrenadores ordenados por
 * años de experiencia de mayor a menor.
 * </p>
 *
 * @author Rubén Fernández
 * @version 1.0
 */
public class EntrenadorControlador {

    // El DAO es quien se conecta a MySQL.
    private EntrenadorDAO entrenadorDAO = new EntrenadorDAO();

    /**
     * Registra un nuevo entrenador en la base de datos.
     * @param nombre nombre completo del entrenador
     * @param dni    DNI del entrenador (debe ser único en la BD)
     * @param tel    número de teléfono
     * @param correo dirección de correo electrónico
     * @param dir    dirección postal
     * @param esp    especialidad (fitness, yoga, natación, etc.)
     * @param exp    años de experiencia en el sector
     * @param fecha  fecha de incorporación al centro (formato AAAA-MM-DD)
     */

    // Crea un entrenador con id 0 (MySQL asigna el real con AUTO_INCREMENT)
    public void registrar(String nombre, String dni, String tel, String correo,
                          String dir, String esp, int exp, String fecha) {
        entrenadorDAO.insertar(new Entrenador(0, nombre, dni, tel, correo,
                dir, esp, exp, fecha));
    }

    /**
     * Lista todos los entrenadores ordenados de mayor a menor años de experiencia.
     * {@link Entrenador}.
     */
    public void listar() {
        List<Entrenador> lista = entrenadorDAO.listarTodos();
        if (lista.isEmpty()) { System.out.println("No hay entrenadores."); return; }
        // TreeSet ordena automáticamente al insertar usando el compareTo de entrenador
        // para ordenar de mayor a menor años de experiencia
        TreeSet<Entrenador> ordenados = new TreeSet<>(lista);
        System.out.println("Entrenadores ordenados por experiencia:");
        ordenados.forEach(System.out::println);
    }

    /**
     * Elimina un entrenador de la base de datos.
     * <p>
     * Comprueba primero que el entrenador existe usando
     * {@code .stream().noneMatch()}. Si no existe, lanza
     * {@link EntidadNoEncontradaException}. El {@code ON DELETE SET NULL}
     * de la BD deja las actividades del entrenador sin borrar, poniendo
     * su {@code id_entrenador} a NULL.
     * </p>
     *
     * @param id identificador del entrenador a eliminar
     */
    public void eliminar(int id) {
        // Comprobamos que el entrenador existe antes de intentar eliminarlo
        try {
            if (entrenadorDAO.listarTodos().stream().noneMatch(e -> e.getId() == id))
                throw new EntidadNoEncontradaException("Entrenador no encontrado.");
            entrenadorDAO.eliminar(id);
        } catch (EntidadNoEncontradaException e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }

    /**
     * Devuelve la lista completa de entrenadores para uso de otros módulos.
     * <p>
     * Permite que la vista u otros controladores accedan a los entrenadores
     * sin llamar al DAO directamente, respetando la arquitectura por capas.
     * </p>
     *
     * @return lista con todos los entrenadores registrados
     */
    public List<Entrenador> obtenerTodos() {
        return entrenadorDAO.listarTodos();
    }
}
