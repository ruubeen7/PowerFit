package dao;
import Interfaces.Gestionable;
import conexionBD.ConexionBD;
import dto.Actividad;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO (Data Access Object) para la entidad {@link Actividad}.
 * <p>
 * Implementa {@link Gestionable}, que obliga a proporcionar {@code insertar()}, {@code listarTodos()}
 * y {@code eliminar()}. Añade además {@code listarPorCategoria()}, {@code actualizar()} y
 * {@code contarInscritos()} para cubrir todas las necesidades del negocio.
 Todas las operaciones usan sentencias preparadas para evitar
 * inyección SQL y cierran los recursos automáticamente al terminar.
 * </p>
 *
 * @author Rubén Fernández
 * @version 1.0
 */
// Implementa Gestionable<Actividad>, que obliga a tener insertar(), listarTodos() y eliminar().
public class ActividadDAO implements Gestionable<Actividad> {

    /**
     * Inserta una nueva actividad en la tabla {@code actividades}.
     * <p>
     * El ID del objeto se ignora; MySQL lo genera con AUTO_INCREMENT.
     * </p>
     *
     * @param a objeto {@link Actividad} con los datos a insertar
     */
    public void insertar(Actividad a) {
        // Los ? son parámetros que se rellenan después.
        String sql = "INSERT INTO actividades (nombre, horario, duracion, aforo_maximo, nivel_dificultad, precio, categoria, id_entrenador, id_categoria) VALUES (?,?,?,?,?,?,?,?,?)";
        // Abrimos conexión y PreparedStatement: si algo falla, Java los cierra solo
        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            // Rellenamos cada ? del SQL en orden
            ps.setString(1, a.getNombre());
            ps.setString(2, a.getHorario());
            ps.setInt(3, a.getDuracion());
            ps.setInt(4, a.getAforoMaximo());
            ps.setString(5, a.getNivelDificultad());
            ps.setDouble(6, a.getPrecio());
            ps.setString(7, a.getCategoria());
            ps.setInt(8, a.getIdEntrenador());
            ps.setInt(9, a.getIdCategoria());
            // Ejecutamos el INSERT en la base de datos
            ps.executeUpdate();
            System.out.println("Actividad registrada correctamente.");

        } catch (SQLException e) {
            System.out.println("Error al insertar actividad: " + e.getMessage());
        }
    }

    /**
     * Recupera todas las actividades de la tabla {@code actividades}.
     *
     * @return lista con todas las actividades; vacía si no hay ninguna o si ocurre un error
     */
    public List<Actividad> listarTodos() {
        // Lista vacía donde meteremos las actividades que traigamos de MySQL
        List<Actividad> lista = new ArrayList<>();
        String sql = "SELECT * FROM actividades";
        // Abrimos conexión, preparamos la query y ejecutamos el SELECT.
        // El ResultSet (rs) es la "tabla de resultados" que nos devuelve MySQL.
        // Los tres se cierran solos al salir del bloque aunque haya un error.
        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            // rs.next() avanza una fila y devuelve false cuando ya no hay más
            while (rs.next()) {
                // Por cada fila construimos un objeto Actividad cogiendo cada columna por su nombre
                lista.add(new Actividad(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("horario"),
                        rs.getInt("duracion"),
                        rs.getInt("aforo_maximo"),
                        rs.getString("nivel_dificultad"),
                        rs.getDouble("precio"),
                        rs.getString("categoria"),
                        rs.getInt("id_entrenador"),
                        rs.getInt("id_categoria")
                )); // Añadimos la actividad a la lista
            }
        } catch (SQLException e) {
            // Si MySQL falla, mostramos el error y devolvemos la lista vacía
            System.out.println("Error al listar actividades: " + e.getMessage());
        }
        return lista;
    }

    /**
     * Recupera las actividades que pertenecen a una categoría concreta.
     *
     * @param categoria nombre de la categoría a filtrar (ej. "cardio", "fuerza")
     * @return lista de actividades de esa categoría; vacía si no hay ninguna
     */
    public List<Actividad> listarPorCategoria(String categoria) {
        // Lista vacía donde meteremos solo las actividades de esa categoría
        List<Actividad> lista = new ArrayList<>();
        // Solo traemos las actividades que tengan esa categoría concreta
        String sql = "SELECT * FROM actividades WHERE categoria = ?";
        // Abrimos conexión y PreparedStatement. si algo falla, Java lo cierra solo
        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            // Rellenamos el ? con la categoría que nos han pasado
            ps.setString(1, categoria);
            ResultSet rs = ps.executeQuery();
            // rs.next() avanza una fila y devuelve false cuando ya no hay más
            while (rs.next()) {
                // Por cada fila construimos un objeto Actividad cogiendo cada columna por su nombre
                lista.add(new Actividad(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("horario"),
                        rs.getInt("duracion"),
                        rs.getInt("aforo_maximo"),
                        rs.getString("nivel_dificultad"),
                        rs.getDouble("precio"),
                        rs.getString("categoria"),
                        rs.getInt("id_entrenador"),
                        rs.getInt("id_categoria")
                )); // Añadimos la actividad a la lista
            }
        } catch (SQLException e) {
            // Si MySQL falla, mostramos el error y devolvemos la lista vacía
            System.out.println("Error al filtrar por categoría: " + e.getMessage());
        }
        return lista;
    }

    /**
     * Actualiza los campos modificables de una actividad existente.
     * @param a objeto {@link Actividad} con los nuevos datos (debe tener el ID correcto)
     */
    public void actualizar(Actividad a) {
        // Set primero con los valores nuevos, WHERE al final para añadirlo a la actividad correcta
        // Sin el WHERE id=? se modificarían todas las actividades a la vez
        String sql = "UPDATE actividades SET horario=?, precio=?, aforo_maximo=?, nivel_dificultad=?, id_entrenador=?, id_categoria=? WHERE id=?";
        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            // Rellenamos los set en orden
            ps.setString(1, a.getHorario());
            ps.setDouble(2, a.getPrecio());
            ps.setInt(3, a.getAforoMaximo());
            ps.setString(4, a.getNivelDificultad());
            ps.setInt(5, a.getIdEntrenador());
            ps.setInt(6, a.getIdCategoria());
            // El where va siempre al final, es el último ?
            ps.setInt(7, a.getId());
            // executeUpdate para INSERT, UPDATE y DELETE ya que no devuelve filas
            ps.executeUpdate();
            System.out.println("Actividad actualizada correctamente.");

        } catch (SQLException e) {
            System.out.println("Error al actualizar actividad: " + e.getMessage());
        }
    }

    /**
     * Elimina una actividad de la tabla {@code actividades} por su identificador.
     * <p>
     * El {@code ON DELETE CASCADE} de la BD borra automáticamente las
     * inscripciones y reservas asociadas a esta actividad.
     * </p>
     *
     * @param id identificador de la actividad a eliminar
     */
    public void eliminar(int id) {
        // Solo necesitamos el ID para saber qué actividad borrar
        String sql = "DELETE FROM actividades WHERE id = ?";
        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            // Rellenamos el ? con el ID a eliminar
            ps.setInt(1, id);
            // executeUpdate también se usa para DELETE, igual que para INSERT y UPDATE
            ps.executeUpdate();
            System.out.println("Actividad eliminada correctamente.");

        } catch (SQLException e) {
            System.out.println("Error al eliminar actividad: " + e.getMessage());
        }
    }

    /**
     * Cuenta el número de socios inscritos en una actividad concreta.
     * <p>
     * Ejecuta un {@code COUNT(*)} sobre la tabla {@code inscripciones}.
     * Usado por {@link dao.ActividadDAO} y el controlador de inscripciones
     * para comprobar si quedan plazas antes de permitir una nueva inscripción.
     * </p>
     *
     * @param idActividad identificador de la actividad
     * @return número de inscritos; {@code 0} si falla la consulta
     */
    public int contarInscritos(int idActividad) {
        // COUNT(*) devuelve cuántas filas hay en inscripciones para esa actividad
        String sql = "SELECT COUNT(*) FROM inscripciones WHERE id_actividad = ?";
        // Abrimos conexión y PreparedStatement, si algo falla, Java los cierra solo
        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            // Rellenamos el ? con el ID de la actividad
            ps.setInt(1, idActividad);
            ResultSet rs = ps.executeQuery();
            // if en vez de while porque COUNT siempre devuelve una fila
            // getInt(1) coge el valor de la primera columna del resultado
            if (rs.next()) return rs.getInt(1);

        } catch (SQLException e) {
            System.out.println("Error al contar inscritos: " + e.getMessage());
        }
        // Si algo falla devolvemos 0. El controlador lo usará para comprobar el aforo
        return 0;
    }
}
