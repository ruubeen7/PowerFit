package dto;

public class Inscripcion {

    private int id;
    private int idSocio;
    private int idActividad;
    private int idEntrenador;
    private String fecha;
    private double importe;

    public Inscripcion(int id, int idSocio, int idActividad, int idEntrenador, String fecha, double importe) {
        this.id = id;
        this.idSocio = idSocio;
        this.idActividad = idActividad;
        this.idEntrenador = idEntrenador;
        this.fecha = fecha;
        this.importe = importe;
    }

    // Constructor vacío
    public Inscripcion() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getIdSocio() { return idSocio; }
    public void setIdSocio(int idSocio) { this.idSocio = idSocio; }

    public int getIdActividad() { return idActividad; }
    public void setIdActividad(int idActividad) { this.idActividad = idActividad; }

    public int getIdEntrenador() { return idEntrenador; }
    public void setIdEntrenador(int idEntrenador) { this.idEntrenador = idEntrenador; }

    public String getFecha() { return fecha; }
    public void setFecha(String fecha) { this.fecha = fecha; }

    public double getImporte() { return importe; }
    public void setImporte(double importe) { this.importe = importe; }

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
