package controlador;

import dao.ReservaDAO;
import dto.Reserva;
import java.util.LinkedList;
import java.util.stream.Collectors;

public class ReservaControlador {
    // El DAO es quien se conecta a MySQL.
    private ReservaDAO reservaDAO = new ReservaDAO();
    // Registra siempre con estado "pendiente", porque una reserva recién creada aún no está confirmada por el gimnasio.
    // posteriormente ya el gimnasio la marca como confirmada o cancelada. El id es 0 porque se asigna en la BD con AUTO_INCREMENT
    public void registrar(int idSocio, int idActividad, String fecha) {
        reservaDAO.insertar(new Reserva(0, idSocio, idActividad, fecha, "pendiente"));
    }
    // Llama al DAO que hace un JOIN para mostrar el nombre de la actividad en vez del ID numérico
    public void verReservasSocio(int idSocio) {
        reservaDAO.reservasSocio(idSocio);
    }
    // Cancela == pone estado "cancelada" en BD
    public void cancelar(int id) {
        reservaDAO.cancelar(id);
    }
    // Confirma == pone estado  "confirmada" en BD
    public void confirmar(int id) {
        reservaDAO.cambiarEstado(id, "confirmada");
    }
    // LinkedList implementa Queue, así que el primero en llegar es el primero en salir (según orden de inserción en BD)
    // Creamos la cola con un stream que:
    //   1. Pide todas las reservas al DAO
    //   2. filter() se queda solo con las que tienen estado "pendiente"
    //   3. collect(Collectors.toCollection(LinkedList::new)) mete los resultados directamente en un LinkedList nuevo
    public void verColaPendientes() {
        LinkedList<Reserva> cola = reservaDAO.listarTodas().stream()
                .filter(r -> r.getEstado().equals("pendiente"))
                .collect(Collectors.toCollection(LinkedList::new));
        if (cola.isEmpty()) System.out.println("No hay reservas pendientes.");
        else { System.out.println("Cola de reservas pendientes (" + cola.size() + "):"); cola.forEach(System.out::println); }
    }
}