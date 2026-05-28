package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

// Esta clase gestiona la conexión con MySQL
public class ConexionBD {

    // Datos de conexión
    private static final String URL = "jdbc:mysql://localhost:3306/powerfit";
    private static final String USUARIO = "root";
    private static final String CONTRASENA = "";

    // Método que devuelve la conexión
    // static: no hace falta crear un objeto ConexionBD para llamar a este método.
    // Simplemente hacer ConexionBD.getConexion() desde cualquier DAO.
    // Lanzamos una SQL Exception si MySQL no está arrancado o la contraseña es incorrecta,
    //  para que el DAO la capture con el try-catch.
    public static Connection getConexion() throws SQLException {
        // DriverManager es la clase de Java que sabe cómo abrir conexiones JDBC.
        // Le pasamos la URL, usuario y contraseña y nos devuelve un objeto Connection.
        return DriverManager.getConnection(URL, USUARIO, CONTRASENA);
    }
}