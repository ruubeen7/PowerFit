package dao;
import Interfaces.Gestionable;
import dto.Socio;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
// Implementa Gestionable<Socio>, que obliga a tener insertar(), listarTodos() y eliminar().
public class SocioDAO implements Gestionable<Socio> {
    @Override
    public void insertar(Socio s) {
        // Los ? son parámetros que se rellenan después.
        String sql = "INSERT INTO socios (nombre, dni, telefono, correo, direccion, fecha_alta) VALUES (?,?,?,?,?,?)";
        // Abrimos conexión y PreparedStatement: si algo falla, Java los cierra solo
        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            // Rellenamos cada ? del SQL en orden
            ps.setString(1, s.getNombre());
            ps.setString(2, s.getDni());
            ps.setString(3, s.getTelefono());
            ps.setString(4, s.getCorreo());
            ps.setString(5, s.getDireccion());
            ps.setDate(6, Date.valueOf(s.getFechaAlta()));
            // Ejecutamos el INSERT en la base de datos
            ps.executeUpdate();
            System.out.println("Socio registrado correctamente.");

        } catch (SQLException e) {
            // Si el DNI ya existe (es UNIQUE en la BD) capturamos el error aquí y lo mostramos sin que el programa pete.
            System.out.println("Error al insertar socio: " + e.getMessage());
        }
    }
    @Override
    public List<Socio> listarTodos() {
        // Lista vacía donde meteremos los socios que traigamos de MySQL
        List<Socio> lista = new ArrayList<>();
        String sql = "SELECT * FROM socios";
        // Abrimos conexión, preparamos la query y ejecutamos el SELECT.
        // El ResultSet (rs) es la "tabla de resultados" que nos devuelve MySQL.
        // Los tres se cierran solos al salir del bloque aunque haya un error.
        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            // rs.next() avanza una fila y devuelve false cuando ya no hay más
            while (rs.next()) {
                // Por cada fila construimos un objeto Socio cogiendo cada columna por su nombre
                Socio s = new Socio(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("dni"),
                        rs.getString("telefono"),
                        rs.getString("correo"),
                        rs.getString("direccion"),
                        rs.getDate("fecha_alta").toLocalDate()
                );
                lista.add(s);  // Añadimos el socio a la lista
            }
        } catch (SQLException e) {
            // Si MySQL falla, mostramos el error y devolvemos la lista vacía
            System.out.println("Error al listar socios: " + e.getMessage());
        }
        return lista;
    }

    public Socio buscarPorId(int id) {
        // Solo traemos el socio que tenga ese ID concreto
        String sql = "SELECT * FROM socios WHERE id = ?";
        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            // Rellenamos el ? con el ID que nos han pasado
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            // if en vez de while porque como mucho nos devuelve una fila (el ID es único)
            if (rs.next()) {
                // Encontramos el socio, lo construimos y lo devolvemos directamente
                return new Socio(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("dni"),
                        rs.getString("telefono"),
                        rs.getString("correo"),
                        rs.getString("direccion"),
                        rs.getDate("fecha_alta").toLocalDate()
                );
            }
            // Si el if no entró es que no existe ningún socio con ese ID
        } catch (SQLException e) {
            System.out.println("Error al buscar socio: " + e.getMessage());
        }
        // Llegamos aquí si no se encontró el socio o si hubo un error
        // El controlador comprueba si es null para lanzar EntidadNoEncontradaException
        return null;
    }
    public void actualizar(Socio s) {
        // SET primero con los valores nuevos, WHERE al final para añadirlos al socio correcto
        // Sin el WHERE id=? se modificarían TODOS los socios a la vez
        String sql = "UPDATE socios SET nombre=?, telefono=?, correo=?, direccion=? WHERE id=?";
        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            // Rellenamos los SET en orden
            ps.setString(1, s.getNombre());
            ps.setString(2, s.getTelefono());
            ps.setString(3, s.getCorreo());
            ps.setString(4, s.getDireccion());
            // El WHERE va siempre al final,  es el último ?
            ps.setInt(5, s.getId());
            ps.executeUpdate(); // executeUpdate para INSERT, UPDATE y DELETE ya que no no devuelve filas
            System.out.println("Socio actualizado correctamente.");

        } catch (SQLException e) {
            System.out.println("Error al actualizar socio: " + e.getMessage());
        }
    }
    @Override
    public void eliminar(int id) {
        // Solo necesitamos el ID para saber qué socio borrar
        String sql = "DELETE FROM socios WHERE id = ?";
        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            // Rellenamos el ? con el ID a eliminar
            ps.setInt(1, id);
            // executeUpdate también se usa para DELETE, igual que para INSERT y UPDATE
            ps.executeUpdate();
            // El ON DELETE CASCADE de la BBDD borra automáticamente las inscripciones, cuotas y reservas de este socio
            System.out.println("Socio eliminado correctamente.");

        } catch (SQLException e) {
            System.out.println("Error al eliminar socio: " + e.getMessage());
        }
    }
}
