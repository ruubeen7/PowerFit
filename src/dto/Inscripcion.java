package dto;

/**
 * Representa la inscripción de un socio en una actividad deportiva.
 * <p>
 * El importe almacenado refleja el plan del socio en el momento de la
 * inscripción: {@code 0.0 €} para Plan Premium (actividades incluidas)
 * y {@code 8.0 €} para Plan Básico (extra por actividad).
 * </p>
 *
 * @author Rubén Fernández
 * @version 1.0
 */
public class Inscripcion {

    private int id;
    private int idSocio;
    private int idActividad;
    private int idEntrenador;
    private String fecha;
    private double importe;

    /**
     * Constructor con todos los campos de la inscripción.
     *
     * @param id           identificador único (generado por AUTO_INCREMENT en MySQL)
     * @param idSocio      identificador del socio inscrito
     * @param idActividad  identificador de la actividad
     * @param idEntrenador identificador del entrenador responsable
     * @param fecha        fecha de la inscripción (formato AAAA-MM-DD)
     * @param importe      importe cobrado: 0.0 si Plan Premium, 8.0 si Plan Básico
     */
    public Inscripcion(int id, int idSocio, int idActividad, int idEntrenador, String fecha, double importe) {
        this.id = id;
        this.idSocio = idSocio;
        this.idActividad = idActividad;
        this.idEntrenador = idEntrenador;
        this.fecha = fecha;
        this.importe = importe;
    }

    /** Constructor vacío necesario para algunas operaciones de la capa DAO. */
    public Inscripcion() {}

    /**
     * Devuelve el identificador de la inscripción.
     * @return id
     */
    public int getId() { return id; }

    /**
     * Establece el identificador de la inscripción.
     * @param id nuevo identificador
     */
    public void setId(int id) { this.id = id; }

    /**
     * Devuelve el identificador del socio.
     * @return idSocio
     */
    public int getIdSocio() { return idSocio; }

    /**
     * Establece el identificador del socio.
     * @param idSocio nuevo identificador de socio
     */
    public void setIdSocio(int idSocio) { this.idSocio = idSocio; }

    /**
     * Devuelve el identificador de la actividad.
     * @return idActividad
     */
    public int getIdActividad() { return idActividad; }

    /**
     * Establece el identificador de la actividad.
     * @param idActividad nuevo identificador de actividad
     */
    public void setIdActividad(int idActividad) { this.idActividad = idActividad; }

    /**
     * Devuelve el identificador del entrenador responsable.
     * @return idEntrenador
     */
    public int getIdEntrenador() { return idEntrenador; }

    /**
     * Establece el identificador del entrenador responsable.
     * @param idEntrenador nuevo identificador de entrenador
     */
    public void setIdEntrenador(int idEntrenador) { this.idEntrenador = idEntrenador; }

    /**
     * Devuelve la fecha de la inscripción.
     * @return fecha en formato AAAA-MM-DD
     */
    public String getFecha() { return fecha; }

    /**
     * Establece la fecha de la inscripción.
     * @param fecha nueva fecha en formato AAAA-MM-DD
     */
    public void setFecha(String fecha) { this.fecha = fecha; }

    /**
     * Devuelve el importe cobrado por la inscripción.
     * @return importe en euros (0.0 = Plan Premium, 8.0 = Plan Básico)
     */
    public double getImporte() { return importe; }

    /**
     * Establece el importe cobrado por la inscripción.
     * @param importe nuevo importe en euros
     */
    public void setImporte(double importe) { this.importe = importe; }

    /**
     * Devuelve una representación textual completa de la inscripción.
     *
     * @return cadena con todos los campos de la inscripción
     */
    @Override
    public String toString() {
        return "ID: " + id +
                " | Socio ID: " + idSocio +
                " | Actividad ID: " + idActividad +
                " | Entrenador ID: " + idEntrenador +
                " | Fecha: " + fecha +
                " | Importe: " + importe + "€";
    }
}
