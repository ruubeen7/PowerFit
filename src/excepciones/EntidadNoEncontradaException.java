package excepciones;

// Se lanza cuando buscamos algo por ID y no existe en la base de datos
public class EntidadNoEncontradaException extends Exception {

    public EntidadNoEncontradaException(String mensaje) {
        super(mensaje);
    }
}