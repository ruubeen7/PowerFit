package dto;

/**
 * Representa una categoría de actividades deportivas del gimnasio PowerFit Center.
 * <p>
 * Ejemplos de categorías: cardio, fuerza, acuática...
 * Cada {@link Actividad} debe estar asociada obligatoriamente a una categoría.
 * </p>
 *
 * @author Rubén Fernández
 * @version 1.0
 */
public class Categoria {

    private int id;
    private String nombre;

    /**
     * Constructor con todos los campos de la categoría.
     *
     * @param id     identificador único (generado por AUTO_INCREMENT en MySQL)
     * @param nombre nombre de la categoría (ej. "cardio", "fuerza", "relajacion")
     */
    public Categoria(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    /** Constructor vacío necesario para algunas operaciones de la capa DAO. */
    public Categoria() {}

    /**
     * Devuelve el identificador de la categoría.
     * @return id
     */
    public int getId() { return id; }

    /**
     * Establece el identificador de la categoría.
     * @param id nuevo identificador
     */
    public void setId(int id) { this.id = id; }

    /**
     * Devuelve el nombre de la categoría.
     * @return nombre
     */
    public String getNombre() { return nombre; }

    /**
     * Establece el nombre de la categoría.
     * @param nombre nuevo nombre
     */
    public void setNombre(String nombre) { this.nombre = nombre; }

    /**
     * Devuelve los datos de la categoría.
     *
     * @return cadena con el id y el nombre de la categoría
     */
    @Override
    public String toString() {
        return "ID: " + id + " | Categoría: " + nombre;
    }
}
