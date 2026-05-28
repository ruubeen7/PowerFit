package dto;

import java.util.Comparator;

/**
 * Representa una actividad deportiva ofertada por el gimnasio PowerFit Center.
 * <p>
 * Incluye dos {@link Comparator} estáticos ({@link #porPrecio} y {@link #porAforo})
 * que permiten ordenar listas de actividades sin necesidad de implementar
 * {@code Comparable}, dando flexibilidad para elegir el criterio en cada momento.
 * </p>
 *
 * @author Rubén Fernández
 * @version 1.0
 */
public class Actividad {

    private int id;
    private String nombre;
    private String horario;
    private int duracion;       // en minutos
    private int aforoMaximo;
    private String nivelDificultad;
    private double precio;
    private String categoria;
    private int idEntrenador;
    private int idCategoria;    // cardio, fuerza, relajación etc

    /**
     * Constructor con todos los campos de la actividad.
     *
     * @param id               identificador único (generado por AUTO_INCREMENT en MySQL)
     * @param nombre           nombre de la actividad (ej. "Spinning", "Yoga")
     * @param horario          descripción del horario (ej. "Lunes y Miércoles 09:00")
     * @param duracion         duración de la sesión en minutos
     * @param aforoMaximo      número máximo de plazas disponibles
     * @param nivelDificultad  nivel de dificultad (Principiante, Medio, Avanzado)
     * @param precio           precio mensual o por sesión en euros
     * @param categoria        nombre de la categoría (ej. "cardio", "fuerza")
     * @param idEntrenador     identificador del entrenador responsable
     * @param idCategoria      identificador de la categoría en la tabla {@code categorias}
     */
    public Actividad(int id, String nombre, String horario, int duracion,
                     int aforoMaximo, String nivelDificultad, double precio,
                     String categoria, int idEntrenador, int idCategoria) {
        this.id = id;
        this.nombre = nombre;
        this.horario = horario;
        this.duracion = duracion;
        this.aforoMaximo = aforoMaximo;
        this.nivelDificultad = nivelDificultad;
        this.precio = precio;
        this.categoria = categoria;
        this.idEntrenador = idEntrenador;
        this.idCategoria = idCategoria;
    }

    /** Constructor vacío necesario para algunas operaciones de la capa DAO. */
    public Actividad() {}

    /**
     * Comparador que ordena actividades de menor a mayor precio.
     * <p>
     * Usado en {@link controlador.ActividadControlador#ordenarPorPrecio()}.
     * </p>
     */
    public static Comparator<Actividad> porPrecio = Comparator.comparingDouble(Actividad::getPrecio);

    /**
     * Comparador que ordena actividades de mayor a menor aforo máximo.
     * <p>
     * Usado en {@link controlador.ActividadControlador#ordenarPorAforo()}.
     * </p>
     */
    public static Comparator<Actividad> porAforo = (a, b) -> Integer.compare(b.getAforoMaximo(), a.getAforoMaximo());

    /**
     * Devuelve el identificador de la actividad.
     * @return id
     */
    public int getId() { return id; }

    /**
     * Establece el identificador de la actividad.
     * @param id nuevo identificador
     */
    public void setId(int id) { this.id = id; }

    /**
     * Devuelve el nombre de la actividad.
     * @return nombre
     */
    public String getNombre() { return nombre; }

    /**
     * Establece el nombre de la actividad.
     * @param nombre nuevo nombre
     */
    public void setNombre(String nombre) { this.nombre = nombre; }

    /**
     * Devuelve el horario de la actividad.
     * @return horario
     */
    public String getHorario() { return horario; }

    /**
     * Establece el horario de la actividad.
     * @param horario nuevo horario
     */
    public void setHorario(String horario) { this.horario = horario; }

    /**
     * Devuelve la duración de la sesión en minutos.
     * @return duracion
     */
    public int getDuracion() { return duracion; }

    /**
     * Establece la duración de la sesión en minutos.
     * @param duracion nueva duración
     */
    public void setDuracion(int duracion) { this.duracion = duracion; }

    /**
     * Devuelve el aforo máximo de la actividad.
     * @return aforoMaximo
     */
    public int getAforoMaximo() { return aforoMaximo; }

    /**
     * Establece el aforo máximo de la actividad.
     * @param aforoMaximo nuevo aforo máximo
     */
    public void setAforoMaximo(int aforoMaximo) { this.aforoMaximo = aforoMaximo; }

    /**
     * Devuelve el nivel de dificultad de la actividad.
     * @return nivelDificultad
     */
    public String getNivelDificultad() { return nivelDificultad; }

    /**
     * Establece el nivel de dificultad de la actividad.
     * @param nivelDificultad nuevo nivel de dificultad
     */
    public void setNivelDificultad(String nivelDificultad) { this.nivelDificultad = nivelDificultad; }

    /**
     * Devuelve el precio de la actividad en euros.
     * @return precio
     */
    public double getPrecio() { return precio; }

    /**
     * Establece el precio de la actividad en euros.
     * @param precio nuevo precio
     */
    public void setPrecio(double precio) { this.precio = precio; }

    /**
     * Devuelve el nombre de la categoría de la actividad.
     * @return categoria
     */
    public String getCategoria() { return categoria; }

    /**
     * Establece el nombre de la categoría de la actividad.
     * @param categoria nueva categoría
     */
    public void setCategoria(String categoria) { this.categoria = categoria; }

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
     * Devuelve el identificador de la categoría en la tabla {@code categorias}.
     * @return idCategoria
     */
    public int getIdCategoria() { return idCategoria; }

    /**
     * Establece el identificador de la categoría.
     * @param idCategoria nuevo identificador de categoría
     */
    public void setIdCategoria(int idCategoria) { this.idCategoria = idCategoria; }

    /**
     * Devuelve los datos de la actividad.
     *
     * @return cadena con todos los campos de la actividad
     */
    @Override
    public String toString() {
        return "ID: " + id + " | " + nombre + " | Horario: " + horario +
                " | Duración: " + duracion + " min | Aforo: " + aforoMaximo +
                " | Nivel: " + nivelDificultad + " | Precio: " + precio +
                "€ | Categoría: " + categoria;
    }
}
