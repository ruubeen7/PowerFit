package dto;

public class Entrenador extends Persona implements Comparable<Entrenador> {

    private String especialidad;
    private int aniosExperiencia;
    private String fechaIncorporacion;

    public Entrenador(int id, String nombre, String dni, String telefono,
                      String correo, String direccion,
                      String especialidad, int aniosExperiencia, String fechaIncorporacion) {
        super(id, nombre, dni, telefono, correo, direccion);
        this.especialidad = especialidad;
        this.aniosExperiencia = aniosExperiencia;
        this.fechaIncorporacion = fechaIncorporacion;
    }

    public Entrenador() {}
    @Override
    public int compareTo(Entrenador otro) {
        return Integer.compare(otro.getAniosExperiencia(), this.getAniosExperiencia());
    }
    public String getEspecialidad() { return especialidad; }
    public void setEspecialidad(String especialidad) { this.especialidad = especialidad; }

    public int getAniosExperiencia() { return aniosExperiencia; }
    public void setAniosExperiencia(int aniosExperiencia) { this.aniosExperiencia = aniosExperiencia; }

    public String getFechaIncorporacion() { return fechaIncorporacion; }
    public void setFechaIncorporacion(String fechaIncorporacion) { this.fechaIncorporacion = fechaIncorporacion; }

    @Override
    public String toString() {
        return super.toString() + " | Especialidad: " + especialidad +
                " | Experiencia: " + aniosExperiencia + " años";
    }
}
