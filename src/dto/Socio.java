package dto;

import java.time.LocalDate;

public class Socio extends Persona implements Comparable<Socio> {

    private LocalDate fechaAlta;

    public Socio(int id, String nombre, String dni, String telefono,
                 String correo, String direccion, LocalDate fechaAlta) {
        super(id, nombre, dni, telefono, correo, direccion);
        this.fechaAlta = fechaAlta;
    }

    public Socio() {}
    @Override
    public int compareTo(Socio otro) {
        return this.getNombre().compareTo(otro.getNombre());
    }
    public LocalDate getFechaAlta() {
        return fechaAlta; }
    public void setFechaAlta(LocalDate fechaAlta) { this.fechaAlta = fechaAlta; }

    @Override
    public String toString() {
        return super.toString() + " | Fecha Alta: " + fechaAlta;
    }
}