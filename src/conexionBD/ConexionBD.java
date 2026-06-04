package conexionBD;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Clase utilitaria que gestiona la conexión con la base de datos MySQL.
 * <p>
 * Centraliza los parámetros de conexión (URL, usuario y contraseña) en
 * constantes privadas y expone un único método estático {@link #getConexion()}
 * para que cualquier DAO pueda obtener una conexión sin duplicar código.
 * </p>
 *
 * @author Rubén Fernández
 * @version 1.0
 */
public class ConexionBD {

    // Datos de conexión
    private static final String URL = "jdbc:mysql://localhost:3306/powerfit";
    private static final String USUARIO = "root";
    private static final String CONTRASENA = "";

    /**
     * Devuelve una nueva conexión con la base de datos {@code powerfit}.
     * <p>
     * static: no hace falta crear un objeto ConexionBD para llamar a este método.
     *Simplemente hacer ConexionBD.getConexion() desde cualquier DAO.
     *Lanzamos una SQL Exception si MySQL no está arrancado o la contraseña es incorrecta,
     * para que el DAO la capture con el try-catch
     * </p>
     *
     * @return objeto {@link Connection} listo para ejecutar sentencias SQL
     * @throws SQLException si MySQL no está arrancado, la URL es incorrecta
     *                      o las credenciales no son válidas
     */
    public static Connection getConexion() throws SQLException {
        // DriverManager es la clase de Java que sabe cómo abrir conexiones JDBC.
        // Le pasamos la URL, usuario y contraseña y nos devuelve un objeto Connection.
        return DriverManager.getConnection(URL, USUARIO, CONTRASENA);
    }
}

