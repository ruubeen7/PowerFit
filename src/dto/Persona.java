package dto;

// Persona es la clase padre de Socio y Entrenador
// Tiene los datos comunes que comparten ambos
public class Persona {

    protected int id;
    protected String nombre;
    protected String dni;
    protected String telefono;
    protected String correo;
    protected  String direccion;

    public Persona(int id, String nombre, String dni, String telefono, String correo, String direccion) {
        this.id = id;
        this.nombre = nombre;
        this.dni = dni;
        this.telefono = telefono;
        this.correo = correo;
        this.direccion = direccion;
    }

    public Persona() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDni() { return dni; }
    public void setDni(String dni) { this.dni = dni; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }

    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }

    @Override
    public String toString() {
        return "ID: " + id + " | Nombre: " + nombre + " | DNI: " + dni +
                " | Teléfono: " + telefono + " | Correo: " + correo;
    }
}
