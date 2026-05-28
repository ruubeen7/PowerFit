package dao;
import dto.Reserva;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ReservaDAO {

    public void insertar(Reserva r) {
        // Los ? son parámetros que se rellenan después.
        // El estado siempre empieza como "pendiente", ya que asi lo fija el controlador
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

    public void cambiarEstado(int idReserva, String nuevoEstado) {
        // SET primero con el nuevo estado, WHERE al final para apuntar a la reserva correcta
        // Sin el WHERE id=? se modificarían todas las reservas a la vez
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

    public void reservasSocio(int idSocio) {
        // JOIN con actividades para mostrar el nombre en vez del id_actividad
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