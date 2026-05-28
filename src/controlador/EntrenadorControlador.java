package controlador;

import dao.EntrenadorDAO;
import dto.Entrenador;
import excepciones.EntidadNoEncontradaException;
import java.util.List;
import java.util.TreeSet;

public class EntrenadorControlador {
    // El DAO es quien se conecta a MySQL.
    private EntrenadorDAO entrenadorDAO = new EntrenadorDAO();
    // Crea un entrenador con id 0 (MySQL asigna el real con AUTO_INCREMENT)
    public void registrar(String nombre, String dni, String tel, String correo,
                          String dir, String esp, int exp, String fecha) {
        entrenadorDAO.insertar(new Entrenador(0, nombre, dni, tel, correo,
                dir, esp, exp, fecha));
    }

    public void listar() {
        List<Entrenador> lista = entrenadorDAO.listarTodos();
        if (lista.isEmpty()) { System.out.println("No hay entrenadores."); return; }
        // TreeSet ordena automáticamente al insertar usando el compareTo de entrenador
        // para ordenar de mayor a menor años de experiencia
        TreeSet<Entrenador> ordenados = new TreeSet<>(lista);
        System.out.println("Entrenadores ordenados por experiencia:");
        ordenados.forEach(System.out::println);
    }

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
    // Devuelve todos los entrenadores para que otros controladores puedan usarlos
    // sin llamar al DAO directamente y respetar la arquitectura por capas
    public List<Entrenador> obtenerTodos() {
        return entrenadorDAO.listarTodos();
    }
}