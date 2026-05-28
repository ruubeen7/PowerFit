package dto;

import java.time.LocalDate;

/**
 * Representa a un socio del gimnasio PowerFit Center.
 * <p>
 * Extiende {@link Persona} añadiendo la fecha de alta. Implementa
 * {@link Comparable} para que los {@code TreeSet}
 * del controlador puedan ordenar socios alfabéticamente por nombre de forma automática.
 * </p>
 *
 * @author Rubén Fernández
 * @version 1.0
 */
public class Socio extends Persona implements Comparable<Socio> {

    private LocalDate fechaAlta;

    /**
     * Constructor con todos los campos del socio.
     *
     * @param id        identificador único (generado por AUTO_INCREMENT en MySQL)
     * @param nombre    nombre completo
     * @param dni       documento nacional de identidad (único en la BD)
     * @param telefono  número de teléfono
     * @param correo    dirección de correo electrónico
     * @param direccion dirección postal
     * @param fechaAlta fecha en que el socio se dio de alta en el gimnasio
     */
    public Socio(int id, String nombre, String dni, String telefono,
                 String correo, String direccion, LocalDate fechaAlta) {
        super(id, nombre, dni, telefono, correo, direccion);
        this.fechaAlta = fechaAlta;
    }

    /** Constructor vacío necesario para algunas operaciones de la capa DAO. */
    public Socio() {}

    /**
     * Compara este socio con otro por nombre alfabéticamente.
     * <p>
     * Usado por {@link java.util.TreeSet} en el controlador para ordenar
     * la lista de socios automáticamente al insertarlos.
     * </p>
     *
     * @param otro socio con el que comparar
     * @return valor negativo, cero o positivo según el orden alfabético
     */
    @Override
    public int compareTo(Socio otro) {
        return this.getNombre().compareTo(otro.getNombre());
    }

    /**
     * Devuelve la fecha de alta del socio.
     * @return fechaAlta
     */
    public LocalDate getFechaAlta() { return fechaAlta; }

    /**
     * Establece la fecha de alta del socio.
     * @param fechaAlta nueva fecha de alta
     */
    public void setFechaAlta(LocalDate fechaAlta) { this.fechaAlta = fechaAlta; }

    /**
     * Devuelve todos los datos del socio incluyendo la fecha de alta.
     *
     * @return cadena con los datos heredados de {@link Persona} más la fecha de alta
     */
    @Override
    public String toString() {
        return super.toString() + " | Fecha Alta: " + fechaAlta;
    }
}
