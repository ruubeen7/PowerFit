package dto;

import java.util.Comparator;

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
    private int idCategoria;// cardio, fuerza, relajación etc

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

    public Actividad() {}
    // ordena actividades por precio de menor a mayor
    public static Comparator<Actividad> porPrecio = Comparator.comparingDouble(Actividad::getPrecio);

    //ordena actividades por aforo máximo de mayor a menor
    public static Comparator<Actividad> porAforo = (a, b) -> Integer.compare(b.getAforoMaximo(), a.getAforoMaximo());
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getHorario() { return horario; }
    public void setHorario(String horario) { this.horario = horario; }

    public int getDuracion() { return duracion; }
    public void setDuracion(int duracion) { this.duracion = duracion; }

    public int getAforoMaximo() { return aforoMaximo; }
    public void setAforoMaximo(int aforoMaximo) { this.aforoMaximo = aforoMaximo; }

    public String getNivelDificultad() { return nivelDificultad; }
    public void setNivelDificultad(String nivelDificultad) { this.nivelDificultad = nivelDificultad; }

    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }

    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    public int getIdEntrenador() {
        return idEntrenador;
    }

    public void setIdEntrenador(int idEntrenador) {
        this.idEntrenador = idEntrenador;
    }

    public int getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(int idCategoria) {
        this.idCategoria = idCategoria;
    }

    @Override
    public String toString() {
        return "ID: " + id + " | " + nombre + " | Horario: " + horario +
                " | Duración: " + duracion + " min | Aforo: " + aforoMaximo +
                " | Nivel: " + nivelDificultad + " | Precio: " + precio +
                "€ | Categoría: " + categoria;
    }
}
