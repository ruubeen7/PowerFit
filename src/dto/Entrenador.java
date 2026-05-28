package dto;

/**
 * Representa a un entrenador del gimnasio PowerFit Center.
 * <p>
 * Extiende de {@link Persona} añadiendo especialidad, años de experiencia
 * y fecha de incorporación. Implementa {@link Comparable}
 * para que los {@code TreeSet} del controlador ordenen entrenadores de mayor
 * a menor años de experiencia de forma automática.
 * </p>
 *
 * @author Rubén Fernández
 * @version 1.0
 */
public class Entrenador extends Persona implements Comparable<Entrenador> {

    private String especialidad;
    private int aniosExperiencia;
    private String fechaIncorporacion;

    /**
     * Constructor con todos los campos del entrenador.
     *
     * @param id                 identificador único (generado por AUTO_INCREMENT en MySQL)
     * @param nombre             nombre completo
     * @param dni                documento nacional de identidad (único en la BD)
     * @param telefono           número de teléfono
     * @param correo             dirección de correo electrónico
     * @param direccion          dirección postal
     * @param especialidad       área de especialización (fitness, yoga, natación, etc.)
     * @param aniosExperiencia   años de experiencia en el sector
     * @param fechaIncorporacion fecha de incorporación al centro (formato AAAA-MM-DD)
     */
    public Entrenador(int id, String nombre, String dni, String telefono,
                      String correo, String direccion,
                      String especialidad, int aniosExperiencia, String fechaIncorporacion) {
        super(id, nombre, dni, telefono, correo, direccion);
        this.especialidad = especialidad;
        this.aniosExperiencia = aniosExperiencia;
        this.fechaIncorporacion = fechaIncorporacion;
    }

    /** Constructor vacío necesario para algunas operaciones de la capa DAO. */
    public Entrenador() {}

    /**
     * Compara este entrenador con otro por años de experiencia de mayor a menor.
     * <p>
     * Usado por {@link java.util.TreeSet} en el controlador para ordenar
     * la lista de entrenadores automáticamente al insertarlos.
     * </p>
     *
     * @param otro entrenador con el que comparar
     * @return valor negativo si este tiene más experiencia, positivo si tiene menos
     */
    @Override
    public int compareTo(Entrenador otro) {
        return Integer.compare(otro.getAniosExperiencia(), this.getAniosExperiencia());
    }

    /**
     * Devuelve la especialidad del entrenador.
     * @return especialidad
     */
    public String getEspecialidad() { return especialidad; }

    /**
     * Establece la especialidad del entrenador.
     * @param especialidad nueva especialidad
     */
    public void setEspecialidad(String especialidad) { this.especialidad = especialidad; }

    /**
     * Devuelve los años de experiencia del entrenador.
     * @return aniosExperiencia
     */
    public int getAniosExperiencia() { return aniosExperiencia; }

    /**
     * Establece los años de experiencia del entrenador.
     * @param aniosExperiencia nuevos años de experiencia
     */
    public void setAniosExperiencia(int aniosExperiencia) { this.aniosExperiencia = aniosExperiencia; }

    /**
     * Devuelve la fecha de incorporación del entrenador al centro.
     * @return fechaIncorporacion en formato AAAA-MM-DD
     */
    public String getFechaIncorporacion() { return fechaIncorporacion; }

    /**
     * Establece la fecha de incorporación del entrenador al centro.
     * @param fechaIncorporacion nueva fecha en formato AAAA-MM-DD
     */
    public void setFechaIncorporacion(String fechaIncorporacion) { this.fechaIncorporacion = fechaIncorporacion; }

    /**
     * Devuelve todos los datos del entrenador.
     *
     * @return cadena con los datos heredados de {@link Persona} más especialidad y años de experiencia
     */
    @Override
    public String toString() {
        return super.toString() + " | Especialidad: " + especialidad +
                " | Experiencia: " + aniosExperiencia + " años";
    }
}
