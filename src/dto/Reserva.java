package dto;

public class Reserva {

    private int id;
    private int idSocio;
    private int idActividad;
    private String fecha;
    private String estado; // pendiente / confirmada / cancelada

    public Reserva(int id, int idSocio, int idActividad, String fecha, String estado) {
        this.id = id;
        this.idSocio = idSocio;
        this.idActividad = idActividad;
        this.fecha = fecha;
        this.estado = estado;
    }

    public Reserva() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getIdSocio() { return idSocio; }
    public void setIdSocio(int idSocio) { this.idSocio = idSocio; }

    public int getIdActividad() { return idActividad; }
    public void setIdActividad(int idActividad) { this.idActividad = idActividad; }

    public String getFecha() { return fecha; }
    public void setFecha(String fecha) { this.fecha = fecha; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    @Override
    public String toString() {
        return "ID: " + id +
                " | Socio ID: " + idSocio +
                " | Actividad ID: " + idActividad +
                " | Fecha: " + fecha +
                " | Estado: " + estado;
    }
}
