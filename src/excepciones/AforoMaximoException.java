package excepciones;

// Se lanza cuando intentamos inscribir a alguien en una actividad
// que ya tiene el aforo completo
public class AforoMaximoException extends Exception {

    public AforoMaximoException(String mensaje) {
        super(mensaje);
    }
}