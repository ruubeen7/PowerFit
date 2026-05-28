package dto;

/**
 * Representa la reserva de plaza de un socio en una actividad deportiva.
 * <p>
 * Una reserva puede tener tres estados posibles: {@code "pendiente"}
 * (recién creada, a la espera de confirmación del gimnasio),
 * {@code "confirmada"} (plaza asegurada) o {@code "cancelada"}
 * (reserva anulada).
 * </p>
 *
 * @author Rubén Fernández
 * @version 1.0
 */
public class Reserva {

    private int id;
    private int idSocio;
    private int idActividad;
    private String fecha;
    private String estado; // pendiente / confirmada / cancelada

    /**
     * Constructor con todos los campos de la reserva.
     *
     * @param id          identificador único (generado por AUTO_INCREMENT en MySQL)
     * @param idSocio     identificador del socio que realiza la reserva
     * @param idActividad identificador de la actividad reservada
     * @param fecha       fecha de la sesión reservada (formato AAAA-MM-DD)
     * @param estado      estado de la reserva: {@code "pendiente"}, {@code "confirmada"} o {@code "cancelada"}
     */
    public Reserva(int id, int idSocio, int idActividad, String fecha, String estado) {
        this.id = id;
        this.idSocio = idSocio;
        this.idActividad = idActividad;
        this.fecha = fecha;
        this.estado = estado;
    }

    /** Constructor vacío necesario para algunas operaciones de la capa DAO. */
    public Reserva() {}

    /**
     * Devuelve el identificador de la reserva.
     * @return id
     */
    public int getId() { return id; }

    /**
     * Establece el identificador de la reserva.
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
     * Devuelve el identificador de la actividad reservada.
     * @return idActividad
     */
    public int getIdActividad() { return idActividad; }

    /**
     * Establece el identificador de la actividad reservada.
     * @param idActividad nuevo identificador de actividad
     */
    public void setIdActividad(int idActividad) { this.idActividad = idActividad; }

    /**
     * Devuelve la fecha de la sesión reservada.
     * @return fecha en formato AAAA-MM-DD
     */
    public String getFecha() { return fecha; }

    /**
     * Establece la fecha de la sesión reservada.
     * @param fecha nueva fecha en formato AAAA-MM-DD
     */
    public void setFecha(String fecha) { this.fecha = fecha; }

    /**
     * Devuelve el estado actual de la reserva.
     * @return estado ({@code "pendiente"}, {@code "confirmada"} o {@code "cancelada"})
     */
    public String getEstado() { return estado; }

    /**
     * Establece el estado de la reserva.
     * @param estado nuevo estado
     */
    public void setEstado(String estado) { this.estado = estado; }

    /**
     * Devuelve los datos de la reserva.
     *
     * @return cadena con todos los campos de la reserva
     */
    @Override
    public String toString() {
        return "ID: " + id +
                " | Socio ID: " + idSocio +
                " | Actividad ID: " + idActividad +
                " | Fecha: " + fecha +
                " | Estado: " + estado;
    }
}
