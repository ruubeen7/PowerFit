package dao;
import conexionBD.ConexionBD;
import dto.Categoria;
import Interfaces.Gestionable;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO (Data Access Object) para la entidad {@link Categoria}.
 * <p>
 * Implementa {@link Gestionable}&lt;{@link Categoria}&gt;, que obliga a
 * proporcionar {@code insertar()}, {@code listarTodos()} y {@code eliminar()}.
 Todas las operaciones usan {@link PreparedStatement} para evitar
 * inyección SQL y cierran los recursos automáticamente al terminar.
 * </p>
 *
 * @author Rubén Fernández
 * @version 1.0
 */
// Implementa Gestionable<Categoria>, que obliga a tener insertar(), listarTodos() y eliminar().
public class CategoriaDAO implements Gestionable<Categoria> {

    /**
     * Inserta una nueva categoría en la tabla {@code categorias}.
     * <p>
     * Solo se inserta el nombre; el ID lo genera MySQL con AUTO_INCREMENT.
     * </p>
     *
     * @param c objeto {@link Categoria} con el nombre a insertar
     */
    public void insertar(Categoria c) {
        // Los ? son parámetros que se rellenan después.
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

    /**
     * Recupera todas las categorías de la tabla {@code categorias}.
     *
     * @return lista con todas las categorías; vacía si no hay ninguna o si ocurre un error
     */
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

    /**
     * Elimina una categoría de la tabla {@code categorias} por su identificador.
     * <p>
     * El {@code ON DELETE SET NULL} de la BD deja las actividades de esta
     * categoría intactas, poniendo su {@code id_categoria} a NULL.
     * </p>
     *
     * @param id identificador de la categoría a eliminar
     */
    public void eliminar(int id) {
        // Solo necesitamos el ID para saber qué categoría borrar
        String sql = "DELETE FROM categorias WHERE id = ?";
        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            // Rellenamos el ? con el ID a eliminar
            ps.setInt(1, id);
            // executeUpdate también se usa para DELETE, igual que para INSERT y UPDATE
            ps.executeUpdate();
            System.out.println("Categoría eliminada.");

        } catch (SQLException e) {
            System.out.println("Error al eliminar categoría: " + e.getMessage());
        }
    }
}
