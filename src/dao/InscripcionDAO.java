package dao;
import conexionBD.ConexionBD;
import dto.Inscripcion;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO (Data Access Object) para la entidad {@link Inscripcion}.
 * <p>
 * Gestiona el acceso a la tabla {@code inscripciones} de la base de datos.
 * Ofrece operaciones de inserción, consulta del historial por socio,
 * listado general y eliminación. El historial usa {@code JOIN} con tres
 * tablas para mostrar nombres legibles en lugar de IDs numéricos.
 *  Todas las operaciones usan {@link PreparedStatement} para evitar
 *  inyección SQL y cierran los recursos automáticamente al terminar.
 * </p>
 *
 * @author Rubén Fernández
 * @version 1.0
 */
public class InscripcionDAO {

    /**
     * Inserta una nueva inscripción en la tabla {@code inscripciones}.
     * <p>
     * El ID del objeto se ignora; MySQL lo genera con AUTO_INCREMENT.
     * </p>
     *
     * @param i objeto {@link Inscripcion} con los datos a insertar
     */
    public void insertar(Inscripcion i) {
        // Los ? son parámetros que se rellenan después.
        String sql = "INSERT INTO inscripciones (id_socio, id_actividad, id_entrenador, fecha, importe) VALUES (?,?,?,?,?)";
        // Abrimos conexión y PreparedStatement, si algo falla, Java los cierra solo
        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            // Rellenamos cada ? del SQL en orden
            ps.setInt(1, i.getIdSocio());
            ps.setInt(2, i.getIdActividad());
            ps.setInt(3, i.getIdEntrenador());
            ps.setString(4, i.getFecha());
            ps.setDouble(5, i.getImporte());
            // Ejecutamos el INSERT en la base de datos
            ps.executeUpdate();
            System.out.println("Inscripción registrada correctamente.");

        } catch (SQLException e) {
            System.out.println("Error al registrar inscripción: " + e.getMessage());
        }
    }

    /**
     * Muestra por pantalla el historial de inscripciones de un socio.
     * <p>
     * Realiza un {@code JOIN} con {@code socios}, {@code actividades} y
     * {@code entrenadores} para mostrar nombres en lugar de IDs numéricos.
     * No construye objetos porque los datos solo se usan para visualizarlos.
     * </p>
     *
     * @param idSocio identificador del socio cuyo historial se consulta
     */
    public void historialSocio(int idSocio) {
        // JOIN con tres tablas para mostrar los nombres como String en vez de IDs numéricos
        String sql = "SELECT i.id, s.nombre AS socio, a.nombre AS actividad, " +
                "e.nombre AS entrenador, i.fecha, i.importe " +
                "FROM inscripciones i " +
                "JOIN socios s ON i.id_socio = s.id " +
                "JOIN actividades a ON i.id_actividad = a.id " +
                "JOIN entrenadores e ON i.id_entrenador = e.id " +
                "WHERE i.id_socio = ?";
        // Abrimos conexión y PreparedStatement, si algo falla, java los cierra solo
        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            // Rellenamos el ? con el ID del socio que nos han pasado
            ps.setInt(1, idSocio);
            ResultSet rs = ps.executeQuery();
            // Usamos un boolean para saber si el ResultSet devolvió algo o no
            boolean hayResultados = false;
            // rs.next() avanza una fila y devuelve false cuando ya no hay más
            while (rs.next()) {
                hayResultados = true;
                System.out.println("──────────────────────────────────────");
                System.out.println("ID Inscripción : " + rs.getInt("id"));
                System.out.println("Socio          : " + rs.getString("socio"));
                System.out.println("Actividad      : " + rs.getString("actividad"));
                System.out.println("Entrenador     : " + rs.getString("entrenador"));
                System.out.println("Fecha          : " + rs.getString("fecha"));
                System.out.println("Importe        : " + rs.getDouble("importe") + "€");
            }
            // Si el while no entró ninguna vez es que no había inscripciones para ese socio
            if (!hayResultados) {
                System.out.println("Este socio no tiene inscripciones.");
            }
            // Si MySQL falla al consultar, mostramos el error y no pete el programa
        } catch (SQLException e) {
            System.out.println("Error al consultar historial: " + e.getMessage());
        }
    }

    /**
     * Recupera todas las inscripciones de la tabla {@code inscripciones}.
     *
     * @return lista con todas las inscripciones; vacía si no hay ninguna o si ocurre un error
     */
    public List<Inscripcion> listarTodas() {
        // Lista vacía donde meteremos las inscripciones que traigamos de la base de datos.
        List<Inscripcion> lista = new ArrayList<>();
        String sql = "SELECT * FROM inscripciones";
        // Abrimos la conexión, preparamos la query y ejecutamos el SELECT.
        // El ResultSet (rs) son los resultados que nos devuelve la base de Datos.
        // Los tres se cierran solos al salir del bloque aunque haya un error.
        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            // rs.next() avanza una fila y devuelve false cuando ya no hay más
            while (rs.next()) {
                // Por cada fila creamos un objeto inscripcion cogiendo cada columna por su nombre
                lista.add(new Inscripcion(
                        rs.getInt("id"),
                        rs.getInt("id_socio"),
                        rs.getInt("id_actividad"),
                        rs.getInt("id_entrenador"),
                        rs.getString("fecha"),
                        rs.getDouble("importe")
                )); // Añadimos la inscripción a la lista
            }
        } catch (SQLException e) {
            // Si MySQL falla, mostramos el error y devolvemos la lista vacía
            System.out.println("Error al listar inscripciones: " + e.getMessage());
        }
        return lista;
    }

    /**
     * Elimina una inscripción de la tabla {@code inscripciones} por su identificador.
     *
     * @param id identificador de la inscripción a eliminar
     */
    public void eliminar(int id) {
        // Solo necesitamos el ID para saber qué inscripción borrar
        String sql = "DELETE FROM inscripciones WHERE id = ?";
        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            // Rellenamos el ? con el ID a eliminar
            ps.setInt(1, id);
            // executeUpdate también se usa para DELETE, igual que para INSERT y UPDATE
            ps.executeUpdate();
            System.out.println("Inscripción eliminada.");
            // Si MySQL falla al eliminar, mostramos el error para que no pete el programa
        } catch (SQLException e) {
            System.out.println("Error al eliminar inscripción: " + e.getMessage());
        }
    }
}
