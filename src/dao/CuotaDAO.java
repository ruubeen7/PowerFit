package dao;
import conexionBD.ConexionBD;
import dto.Cuota;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO (Data Access Object) para la entidad {@link Cuota}.
 * <p>
 * Gestiona el acceso a la tabla {@code cuotas} de la base de datos.
 * Ofrece operaciones para insertar cuotas, marcarlas como pagadas,
 * consultar las pendientes, obtener el historial de un socio y
 * recuperar el importe de la última cuota (usado para determinar el plan).
 Todas las operaciones usan {@link PreparedStatement} para evitar
 * inyección SQL y cierran los recursos automáticamente al terminar.
 * </p>
 *
 * @author Rubén Fernández
 * @version 1.0
 */
public class CuotaDAO {

    /**
     * Inserta una nueva cuota en la tabla {@code cuotas}.
     * @param c objeto {@link Cuota} con los datos a insertar
     */
    public void insertar(Cuota c) {
        // Los ? son parámetros que se rellenan después.
        String sql = "INSERT INTO cuotas (id_socio, mes, anio, importe, pagada, fecha_pago) VALUES (?,?,?,?,?,?)";
        // Abrimos conexión y PreparedStatement, si algo falla, Java los cierra solo
        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            // Rellenamos cada ? del SQL en orden
            ps.setInt(1, c.getIdSocio());
            ps.setInt(2, c.getMes());
            ps.setInt(3, c.getAnio());
            ps.setDouble(4, c.getImporte());
            // guardamos 1 si está pagada, 0 si no
            // c.isPagada() lo que hace es preguntar si la cuota está pagada. Devuelve un true o false.
            //Como MySQL no entiende el true o false porque su columna pagada es un número, lo convertimos:
            if (c.isPagada()) {
                ps.setInt(5, 1);
            } else {
                ps.setInt(5, 0);
            }
            // Rellena el sexto ? con la fecha en que se pagó. Si no está pagada, getFechaPago() devuelve null
            ps.setString(6, c.getFechaPago());
            // Ejecutamos el INSERT en la base de datos
            ps.executeUpdate();
            System.out.println("Cuota registrada correctamente.");
            // Si MySQL falla al registrar, mostramos el error y no pete el programa
        } catch (SQLException e) {
            System.out.println("Error al registrar cuota: " + e.getMessage());
        }
    }

    /**
     * Marca una cuota como pagada y establece la fecha de pago a la fecha actual.
     * <p>
     * Usa {@code LocalDate.now().toString()} para generar el formato
     * {@code AAAA-MM-DD} que MySQL espera en columnas de tipo {@code DATE}.
     * </p>
     *
     * @param idCuota identificador de la cuota a marcar como pagada
     */
    public void marcarComoPagada(int idCuota) {
        // set primero con los valores nuevos, WHERE al final para asignarlo a la cuota correcta
        String sql = "UPDATE cuotas SET pagada = 1, fecha_pago = ? WHERE id = ?";
        // Abrimos conexión y PreparedStatement, si algo falla, java los cierra solo
        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, java.time.LocalDate.now().toString());
            // El WHERE va siempre al final, es el último ?
            ps.setInt(2, idCuota);
            // executeUpdate para INSERT, UPDATE y DELETE ya que no devuelve filas
            ps.executeUpdate();
            System.out.println("Cuota marcada como pagada.");// Si MySQL falla al actualizar, mostramos el error y no pete el programa
        } catch (SQLException e) {
            System.out.println("Error al actualizar cuota: " + e.getMessage());
        }
    }

    /**
     * Muestra por pantalla todas las cuotas que aún no han sido pagadas.
     * <p>
     * Realiza un {@code JOIN} con {@code socios} para mostrar el nombre
     * del socio en lugar de su ID. Los resultados se ordenan cronológicamente por año y mes.
     * </p>
     */
    public void cuotasPendientes() {
        String sql = "SELECT c.id, s.nombre AS socio, c.mes, c.anio, c.importe " +
                "FROM cuotas c " +
                "JOIN socios s ON c.id_socio = s.id " +
                "WHERE c.pagada = 0 " +
                "ORDER BY c.anio, c.mes";
        // Abrimos conexión, preparamos la query y ejecutamos el SELECT.
        // El ResultSet (rs) son los resultados que nos devuelve la base de datos.
        // Los tres se cierran solos al salir del bloque aunque haya un error.
        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            // Usamos un boolean para saber si el ResultSet devolvió algo o no
            boolean hay = false;
            // rs.next() avanza una fila y devuelve false cuando ya no hay más
            while (rs.next()) {
                hay = true;
                // Imprimimos directamente, no necesitamos construir objetos porque no los vamos a manipular
                System.out.println("──────────────────────────────────────");
                System.out.println("ID Cuota : " + rs.getInt("id"));
                System.out.println("Socio    : " + rs.getString("socio"));
                System.out.println("Mes/Año  : " + rs.getInt("mes") + "/" + rs.getInt("anio"));
                System.out.println("Importe  : " + rs.getDouble("importe") + "€");
            }
            // Si el while no entró ninguna vez es que no había cuotas pendientes
            if (!hay) System.out.println("No hay cuotas pendientes.");
            // Si MySQL falla al consultar las cuotas pendientes, mostramos el error para que no pete el programa
        } catch (SQLException e) {
            System.out.println("Error al consultar cuotas: " + e.getMessage());
        }
    }

    /**
     * Recupera el historial de cuotas de un socio concreto, ordenado cronológicamente.
     *
     * @param idSocio identificador del socio
     * @return lista con todas las cuotas del socio; vacía si no tiene ninguna
     */
    public List<Cuota> historialCuotasSocio(int idSocio) {
        // Lista vacía donde meteremos las cuotas que traigamos de MySQL
        List<Cuota> lista = new ArrayList<>();
        // Solo traemos las cuotas de ese socio ordenadas cronológicamente
        String sql = "SELECT * FROM cuotas WHERE id_socio = ? ORDER BY anio, mes";
        // Abrimos conexión y PreparedStatement, si algo falla, java los cierra solo
        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            // Rellenamos el ? con el ID del socio que nos han pasado
            ps.setInt(1, idSocio);
            ResultSet rs = ps.executeQuery();
            // rs.next() avanza una fila y devuelve false cuando ya no hay más
            while (rs.next()) {
                // Por cada fila creamos un objeto cuota cogiendo cada columna por su nombre
                // rs.getInt("pagada") == 1 lo que hace es convertir el int de MySQL de vuelta a boolean
                lista.add(new Cuota(
                        rs.getInt("id"),
                        rs.getInt("id_socio"),
                        rs.getInt("mes"),
                        rs.getInt("anio"),
                        rs.getDouble("importe"),
                        rs.getInt("pagada") == 1,
                        rs.getString("fecha_pago")
                )); // Añadimos la cuota a la lista
            }
        } catch (SQLException e) {
            // Si MySQL falla, mostramos el error y devolvemos la lista vacía
            System.out.println("Error al obtener historial: " + e.getMessage());
        }
        return lista;
    }

    /**
     * Devuelve el importe de la cuota más reciente de un socio.
     * <p>
     * Se usa en {@link controlador.InscripcionControlador} para determinar
     * el plan del socio: 32 € → Plan Premium (inscripción gratis),
     * 25 € → Plan Básico (extra de 8 € por actividad), 0 → sin cuota activa.
     * Usa {@code ORDER BY anio DESC, mes DESC LIMIT 1} para traer solo
     * la cuota más reciente.
     * </p>
     *
     * @param idSocio identificador del socio
     * @return importe de la última cuota, o {@code 0.0} si no tiene ninguna
     */
    public double obtenerUltimaCuota(int idSocio) {
        // LIMIT 1 + ORDER BY anio DESC, mes DESC  lo que hace es devolver solo la cuota más reciente
        String sql = "SELECT importe FROM cuotas WHERE id_socio = ? " +
                "ORDER BY anio DESC, mes DESC LIMIT 1";
        // Abrimos conexión y PreparedStatement, si algo falla, Java los cierra solo
        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            // Rellenamos el ? con el ID del socio que nos han pasado
            ps.setInt(1, idSocio);
            ResultSet rs = ps.executeQuery();
            // if en vez de while porque LIMIT 1 solo devuelve una fila como mucho
            if (rs.next()) return rs.getDouble("importe");

        } catch (SQLException e) {
            System.out.println("Error al obtener cuota: " + e.getMessage());
        }
        // Si no tiene cuotas devolvemos 0, el controlador mostrará "sin cuota activa"
        return 0;
    }
}
