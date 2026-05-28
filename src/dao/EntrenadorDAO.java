package dao;
import Interfaces.Gestionable;
import dto.Entrenador;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

// Implementa Gestionable<Entrenador>, que obliga a tener insertar(), listarTodos() y eliminar().
public class EntrenadorDAO implements Gestionable<Entrenador> {

    public void insertar(Entrenador e) {
        // Los ? son parámetros que se rellenan después.
        String sql = "INSERT INTO entrenadores (nombre, dni, telefono, correo, direccion, especialidad, anios_experiencia, fecha_incorporacion) VALUES (?,?,?,?,?,?,?,?)";
        // Abrimos conexión y PreparedStatement: si algo falla, Java los cierra solo
        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            // Rellenamos cada ? del SQL en orden
            ps.setString(1, e.getNombre());
            ps.setString(2, e.getDni());
            ps.setString(3, e.getTelefono());
            ps.setString(4, e.getCorreo());
            ps.setString(5, e.getDireccion());
            ps.setString(6, e.getEspecialidad());
            ps.setInt(7, e.getAniosExperiencia());
            ps.setString(8, e.getFechaIncorporacion());
            // Ejecutamos el INSERT en la base de datos
            ps.executeUpdate();
            System.out.println("Entrenador registrado correctamente.");

        } catch (SQLException ex) {
            // Si el DNI ya existe (es UNIQUE en la BD) capturamos el error aquí y lo mostramos sin que el programa pete.
            System.out.println("Error al insertar entrenador: " + ex.getMessage());
        }
    }

    public List<Entrenador> listarTodos() {
        // Lista vacía donde meteremos los entrenadores que traigamos de MySQL
        List<Entrenador> lista = new ArrayList<>();
        String sql = "SELECT * FROM entrenadores";
        // Abrimos conexión, preparamos la query y ejecutamos el SELECT.
        // El ResultSet (rs) es la "tabla de resultados" que nos devuelve MySQL.
        // Los tres se cierran solos al salir del bloque aunque haya un error.
        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            // rs.next() avanza una fila y devuelve false cuando ya no hay más
            while (rs.next()) {
                // Por cada fila construimos un objeto Entrenador cogiendo cada columna por su nombre
                lista.add(new Entrenador(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("dni"),
                        rs.getString("telefono"),
                        rs.getString("correo"),
                        rs.getString("direccion"),
                        rs.getString("especialidad"),
                        rs.getInt("anios_experiencia"),
                        rs.getString("fecha_incorporacion")
                ));
                // Añadimos el entrenador a la lista
            }
        } catch (SQLException e) {
            // Si MySQL falla, mostramos el error y devolvemos la lista vacía
            System.out.println("Error al listar entrenadores: " + e.getMessage());
        }
        return lista;
    }

    @Override
    public void eliminar(int id) {
        // Solo necesitamos el ID para saber qué entrenador borrar
        String sql = "DELETE FROM entrenadores WHERE id = ?";
        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            // Rellenamos el ? con el ID a eliminar
            ps.setInt(1, id);
            // executeUpdate también se usa para DELETE, igual que para INSERT y UPDATE
            ps.executeUpdate();
            // El ON DELETE SET NULL de la BBDD deja las actividades de este entrenador
            // sin borrar, solo pone su id_entrenador a NULL
            System.out.println("Entrenador eliminado correctamente.");

        } catch (SQLException e) {
            System.out.println("Error al eliminar entrenador: " + e.getMessage());
        }
    }
}