package excepciones;

// Se lanza cuando el usuario introduce un dato que no tiene sentido
// Por ejemplo un mes 15, un precio negativo, un DNI vacío...
public class DatoInvalidoException extends Exception {

    public DatoInvalidoException(String mensaje) {
        super(mensaje);
    }
}