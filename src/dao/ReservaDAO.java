package dao;
import conexionBD.ConexionBD;
import dto.Reserva;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO (Data Access Object) para la entidad {@link Reserva}.
 * <p>
 * Gestiona el acceso a la tabla {@code reservas} de la base de datos.
 * Ofrece operaciones para insertar reservas, listarlas todas, cambiar
 * su estado, mostrar las de un socio concreto y cancelarlas.
 *Todas las operaciones usan {@link PreparedStatement} para evitar
 * inyección SQL y cierran los recursos automáticamente al terminar.
 * </p>
 *
 * @author Rubén Fernández
 * @version 1.0
 */
public class ReservaDAO {

    /**
     * Inserta una nueva reserva en la tabla {@code reservas}.
     * <p>
     * El estado siempre llega como {@code "pendiente"} porque así lo
     * fija el controlador. El ID se ignora; MySQL lo genera con AUTO_INCREMENT.
     * </p>
     *
     * @param r objeto {@link Reserva} con los datos a insertar
     */
    public void insertar(Reserva r) {
        // Los ? son parámetros que se rellenan después.
        String sql = "INSERT INTO reservas (id_socio, id_actividad, fecha, estado) VALUES (?,?,?,?)";
        // Abrimos conexión y PreparedStatement, si algo falla, java los cierra solo
        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            // Rellenamos cada ? en orden
            ps.setInt(1, r.getIdSocio());
            ps.setInt(2, r.getIdActividad());
            ps.setString(3, r.getFecha());
            ps.setString(4, r.getEstado());
            // Ejecutamos el insert en la base de datos
            ps.executeUpdate();
            System.out.println("Reserva registrada correctamente.");

        } catch (SQLException e) {
            System.out.println("Error al registrar reserva: " + e.getMessage());
        }
    }

    /**
     * Recupera todas las reservas de la tabla {@code reservas}.
     * <p>
     * Usado por el controlador para filtrar con {@code stream()} las
     * reservas pendientes y construir la cola FIFO.
     * </p>
     *
     * @return lista con todas las reservas; vacía si no hay ninguna o si ocurre un error
     */
    public List<Reserva> listarTodas() {
        // Lista vacía donde meteremos las reservas que traigamos de la base de datos.
        List<Reserva> lista = new ArrayList<>();
        String sql = "SELECT * FROM reservas";
        // Abrimos conexión, preparamos la query y ejecutamos el SELECT.
        // El ResultSet (rs) son los resultados que nos devuelve la base de datos.
        // Los tres se cierran solos al salir del bloque aunque haya un error.
        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            // rs.next() avanza una fila y devuelve false cuando ya no hay más
            while (rs.next()) {
                // Por cada fila creamos un objeto reserva cogiendo cada columna por su nombre
                lista.add(new Reserva(
                        rs.getInt("id"),
                        rs.getInt("id_socio"),
                        rs.getInt("id_actividad"),
                        rs.getString("fecha"),
                        rs.getString("estado")
                )); // Añadimos la reserva a la lista
            }
        } catch (SQLException e) {
            // Si MySQL falla, mostramos el error y devolvemos la lista vacía
            System.out.println("Error al listar reservas: " + e.getMessage());
        }
        return lista;
    }

    /**
     * Actualiza el estado de una reserva al valor indicado.
     * <p>
     * El {@code WHERE id=?} garantiza que solo se modifica la reserva
     * indicada; sin él se cambiaría el estado de todas las reservas.
     * </p>
     *
     * @param idReserva   identificador de la reserva a modificar
     * @param nuevoEstado nuevo estado a establecer (ej. {@code "confirmada"})
     */
    public void cambiarEstado(int idReserva, String nuevoEstado) {
        // SET primero con el nuevo estado, WHERE al final para apuntar a la reserva correcta
        String sql = "UPDATE reservas SET estado = ? WHERE id = ?";
        // Abrimos conexión y PreparedStatement, si algo falla, java los cierra solo
        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            // Rellenamos los ? en orden
            ps.setString(1, nuevoEstado);
            // El WHERE va siempre al final, es el último ?
            ps.setInt(2, idReserva);
            // executeUpdate para insert, update y delete ya que no devuelve filas
            ps.executeUpdate();
            System.out.println("Estado de reserva actualizado.");

        } catch (SQLException e) {
            System.out.println("Error al actualizar reserva: " + e.getMessage());
        }
    }

    /**
     * Muestra por pantalla las reservas de un socio concreto, ordenadas por fecha.
     * <p>
     * Realiza un {@code JOIN} con {@code actividades} para mostrar el nombre
     * de la actividad en lugar de su ID numérico.
     * </p>
     *
     * @param idSocio identificador del socio cuyas reservas se consultan
     */
    public void reservasSocio(int idSocio) {
        // ORDER BY r.fecha muestra las reservas en orden cronológico
        String sql = "SELECT r.id, a.nombre AS actividad, r.fecha, r.estado " +
                "FROM reservas r " +
                "JOIN actividades a ON r.id_actividad = a.id " +
                "WHERE r.id_socio = ? " +
                "ORDER BY r.fecha";
        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            // Rellenamos el ? con el ID del socio que nos han pasado
            ps.setInt(1, idSocio);
            ResultSet rs = ps.executeQuery();
            // Usamos un boolean para saber si el ResultSet devolvió algo o no
            boolean hay = false;
            // rs.next() avanza una fila y devuelve false cuando ya no hay más
            while (rs.next()) {
                hay = true;
                // Imprimo por pantalla la información
                System.out.println("──────────────────────────────────────");
                System.out.println("ID Reserva : " + rs.getInt("id"));
                System.out.println("Actividad  : " + rs.getString("actividad"));
                System.out.println("Fecha      : " + rs.getString("fecha"));
                System.out.println("Estado     : " + rs.getString("estado"));
            }
            if (!hay) System.out.println("Este socio no tiene reservas.");

        } catch (SQLException e) {
            System.out.println("Error al consultar reservas: " + e.getMessage());
        }
    }

    /**
     * Cancela una reserva estableciendo su estado a {@code "cancelada"}.
     * <p>
     * El estado se fija directamente en el SQL sin necesidad de pasarlo
     * como parámetro, a diferencia de {@link #cambiarEstado(int, String)}.
     * </p>
     *
     * @param idReserva identificador de la reserva a cancelar
     */
    public void cancelar(int idReserva) {
        // Solo necesitamos el ID para saber qué reserva cancelar
        // El estado se fija directamente a 'cancelada' en el propio SQL
        String sql = "UPDATE reservas SET estado = 'cancelada' WHERE id = ?";
        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            // Rellenamos el ? con el ID a cancelar
            ps.setInt(1, idReserva);
            // executeUpdate para INSERT, UPDATE y DELETE ya que no devuelve filas
            ps.executeUpdate();
            System.out.println("Reserva cancelada.");

        } catch (SQLException e) {
            System.out.println("Error al cancelar reserva: " + e.getMessage());
        }
    }
}
