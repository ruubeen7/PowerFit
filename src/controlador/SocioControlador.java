package controlador;

import dao.SocioDAO;
import dto.Socio;
import excepciones.EntidadNoEncontradaException;
import excepciones.DatoInvalidoException;
import java.time.LocalDate;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;

public class SocioControlador {

    private SocioDAO socioDAO = new SocioDAO();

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

    public void listar() {
        List<Socio> lista = socioDAO.listarTodos();
        if (lista.isEmpty()) { System.out.println("No hay socios registrados."); return; }
        // TreeSet ordena automáticamente por nombre usando Comparable de Socio
        TreeSet<Socio> ordenados = new TreeSet<>(lista);
        System.out.println("Socios ordenados alfabéticamente:");
        Iterator<Socio> it = ordenados.iterator();
        while (it.hasNext()) System.out.println(it.next());
    }

    public void buscar(int id) {
        try {
            Socio s = socioDAO.buscarPorId(id);
            if (s == null) throw new EntidadNoEncontradaException("Socio no encontrado.");
            System.out.println(s);
        } catch (EntidadNoEncontradaException e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }

    public Socio buscarParaModificar(int id) {
        return socioDAO.buscarPorId(id);
    }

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

    public void eliminar(int id) {
        try {
            if (socioDAO.buscarPorId(id) == null)
                throw new EntidadNoEncontradaException("Socio no encontrado.");
            socioDAO.eliminar(id);
        } catch (EntidadNoEncontradaException e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }

    public List<Socio> obtenerTodos() {
        return socioDAO.listarTodos();
    }
}