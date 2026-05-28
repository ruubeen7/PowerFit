package controlador;

import dao.SocioDAO;
import dto.Socio;
import excepciones.EntidadNoEncontradaException;
import excepciones.DatoInvalidoException;
import java.time.LocalDate;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;

/**
 * Controlador para la gestión de socios del gimnasio PowerFit Center.
 * <p>
 * Hace de puente entre el menú (App) y el DAO ({@link SocioDAO}),
 * valida los datos antes de tocar la base de datos y usa
 * excepciones personalizadas para mostrar los errores sin
 * que el programa pete.
 * </p>
 *
 * @author Rubén Fernández
 * @version 1.0
 */
public class SocioControlador {

    private SocioDAO socioDAO = new SocioDAO();

    /**
     * Registra un nuevo socio en la base de datos tras validar los datos.
     * <p>
     * Lanza {@link DatoInvalidoException} si el nombre o el DNI están vacíos.
     * La fecha de alta se establece automáticamente con la fecha actual.
     * </p>
     *
     * @param nombre nombre completo del socio
     * @param dni    DNI del socio (debe ser único en la BD)
     * @param tel    número de teléfono
     * @param correo dirección de correo electrónico
     * @param dir    dirección postal
     */
    public void registrar(String nombre, String dni, String tel,
                          String correo, String dir) {
        try {
            if (nombre.isBlank()) throw new DatoInvalidoException("El nombre no puede estar vacío.");
            if (dni.isBlank())    throw new DatoInvalidoException("El DNI no puede estar vacío.");
            socioDAO.insertar(new Socio(0, nombre, dni, tel, correo, dir, LocalDate.now()));
        } catch (DatoInvalidoException e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }

    /**
     * Lista todos los socios ordenados alfabéticamente por nombre.
     * <p>
     * Utiliza un {@link TreeSet} que ordena automáticamente usando el
     * {@code Comparable} definido en la clase {@link Socio}, y un
     * {@link Iterator} para recorrer e imprimir cada elemento.
     * </p>
     */
    public void listar() {
        List<Socio> lista = socioDAO.listarTodos();
        if (lista.isEmpty()) { System.out.println("No hay socios registrados."); return; }
        // TreeSet ordena automáticamente por nombre usando Comparable de Socio
        TreeSet<Socio> ordenados = new TreeSet<>(lista);
        System.out.println("Socios ordenados alfabéticamente:");
        Iterator<Socio> it = ordenados.iterator();
        while (it.hasNext()) System.out.println(it.next());
    }

    /**
     * Busca un socio por su identificador y lo muestra por pantalla.
     * <p>
     * Lanza {@link EntidadNoEncontradaException} si no existe ningún
     * socio con el ID indicado.
     * </p>
     *
     * @param id identificador del socio a buscar
     */
    public void buscar(int id) {
        try {
            Socio s = socioDAO.buscarPorId(id);
            if (s == null) throw new EntidadNoEncontradaException("Socio no encontrado.");
            System.out.println(s);
        } catch (EntidadNoEncontradaException e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }

    /**
     * Busca y devuelve un socio por su identificador sin mostrar mensajes de error.
     * <p>
     * Pensado para que la vista pueda recuperar el objeto y mostrar sus
     * datos actuales antes de pedir los nuevos valores al usuario.
     * </p>
     *
     * @param id identificador del socio
     * @return el objeto {@link Socio} encontrado, o {@code null} si no existe
     */
    public Socio buscarParaModificar(int id) {
        return socioDAO.buscarPorId(id);
    }

    /**
     * Actualiza el teléfono y el correo de un socio existente.
     * <p>
     * Lanza {@link EntidadNoEncontradaException} si el socio no existe.
     * </p>
     *
     * @param id       identificador del socio a modificar
     * @param telefono nuevo número de teléfono
     * @param correo   nuevo correo electrónico
     */
    public void modificar(int id, String telefono, String correo) {
        try {
            Socio s = socioDAO.buscarPorId(id);
            if (s == null) throw new EntidadNoEncontradaException("Socio no encontrado.");
            s.setTelefono(telefono);
            s.setCorreo(correo);
            socioDAO.actualizar(s);
        } catch (EntidadNoEncontradaException e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }

    /**
     * Elimina un socio de la base de datos.
     * <p>
     * Gracias al {@code ON DELETE CASCADE} definido en la BD, se eliminan
     * también automáticamente sus inscripciones, cuotas y reservas.
     * Lanza {@link EntidadNoEncontradaException} si el socio no existe.
     * </p>
     *
     * @param id identificador del socio a eliminar
     */
    public void eliminar(int id) {
        try {
            if (socioDAO.buscarPorId(id) == null)
                throw new EntidadNoEncontradaException("Socio no encontrado.");
            socioDAO.eliminar(id);
        } catch (EntidadNoEncontradaException e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }

    /**
     * Devuelve la lista completa de socios para uso de otros módulos.
     * <p>
     * Permite que la vista acceda a los socios sin llamar al DAO
     * directamente, respetando la arquitectura por capas.
     * </p>
     *
     * @return lista con todos los socios registrados
     */
    public List<Socio> obtenerTodos() {
        return socioDAO.listarTodos();
    }
}
