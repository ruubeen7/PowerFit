package dao;
import dto.Categoria;
import Interfaces.Gestionable;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

// Implementa Gestionable<Categoria>, que obliga a tener insertar(), listarTodos() y eliminar().
public class CategoriaDAO implements Gestionable<Categoria> {

    public void insertar(Categoria c) {
        // Los ? son parámetros que se rellenan después.
        // Solo insertamos el nombre, el id lo genera mySQL con AUTO_INCREMENT
        String sql = "INSERT INTO categorias (nombre) VALUES (?)";
        // Abrimos conexión y PreparedStatement, si algo falla, Java los cierra solo
        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            // Rellenamos el único ? con el nombre de la categoría
            ps.setString(1, c.getNombre());
            // Lo insertamos en la base de datos
            ps.executeUpdate();
            System.out.println("Categoría añadida correctamente.");

        } catch (SQLException e) {
            System.out.println("Error al añadir categoría: " + e.getMessage());
        }
    }

    public List<Categoria> listarTodos() {
        // Lista vacía donde meteremos las categorías que traigamos de MySQL
        List<Categoria> lista = new ArrayList<>();
        String sql = "SELECT * FROM categorias";
        // Abrimos la conexión, preparamos la query y ejecutamos el SELECT.
        // El ResultSet (rs) son los resultados que nos devuelve MySQL.
        // Los tres se cierran solos al salir del bloque aunque haya un error.
        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            // rs.next() avanza una fila y devuelve falso cuando ya no hay más
            while (rs.next()) {
                // Por cada fila construimos un objeto categoria cogiendo cada columna por su nombre
                lista.add(new Categoria(rs.getInt("id"), rs.getString("nombre"))); // Añadimos la categoría a la lista
            }
        } catch (SQLException e) {
            // Si MySQL falla, mostramos el error y devolvemos la lista vacía
            System.out.println("Error al listar categorías: " + e.getMessage());
        }
        return lista;
    }

    public void eliminar(int id) {
        // Solo necesitamos el ID para saber qué categoría borrar
        String sql = "DELETE FROM categorias WHERE id = ?";
        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            // Rellenamos el ? con el ID a eliminar
            ps.setInt(1, id);
            // executeUpdate también se usa para DELETE, igual que para INSERT y UPDATE
            ps.executeUpdate();
            // El ON DELETE SET NULL de la BBDD deja las actividades de esta categoría
            // sin borrar, solo pone su id_categoria a NULL
            System.out.println("Categoría eliminada.");

        } catch (SQLException e) {
            System.out.println("Error al eliminar categoría: " + e.getMessage());
        }
    }
}