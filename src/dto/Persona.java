package dto;

/**
 * Clase base que representa a una persona dentro del sistema PowerFit Center.
 * <p>
 * Contiene los atributos comunes que comparten {@link Socio} y {@link Entrenador},
 * evitando la duplicación de código mediante herencia. No se instancia directamente;
 * se usa como superclase.
 * </p>
 *
 * @author Rubén Fernández
 * @version 1.0
 */
public class Persona {

    protected int id;
    protected String nombre;
    protected String dni;
    protected String telefono;
    protected String correo;
    protected String direccion;

    /**
     * Constructor con todos los campos de una persona.
     *
     * @param id        identificador único
     * @param nombre    nombre completo
     * @param dni       documento nacional de identidad
     * @param telefono  número de teléfono
     * @param correo    dirección de correo electrónico
     * @param direccion dirección postal
     */
    public Persona(int id, String nombre, String dni, String telefono, String correo, String direccion) {
        this.id = id;
        this.nombre = nombre;
        this.dni = dni;
        this.telefono = telefono;
        this.correo = correo;
        this.direccion = direccion;
    }

    /** Constructor vacío necesario para algunas operaciones de la capa DAO. */
    public Persona() {}

    /**
     * Devuelve el identificador único de la persona.
     * @return id
     */
    public int getId() { return id; }

    /**
     * Establece el identificador único de la persona.
     * @param id nuevo identificador
     */
    public void setId(int id) { this.id = id; }

    /**
     * Devuelve el nombre completo de la persona.
     * @return nombre
     */
    public String getNombre() { return nombre; }

    /**
     * Establece el nombre completo de la persona.
     * @param nombre nuevo nombre
     */
    public void setNombre(String nombre) { this.nombre = nombre; }

    /**
     * Devuelve el DNI de la persona.
     * @return dni
     */
    public String getDni() { return dni; }

    /**
     * Establece el DNI de la persona.
     * @param dni nuevo DNI
     */
    public void setDni(String dni) { this.dni = dni; }

    /**
     * Devuelve el teléfono de la persona.
     * @return telefono
     */
    public String getTelefono() { return telefono; }

    /**
     * Establece el teléfono de la persona.
     * @param telefono nuevo teléfono
     */
    public void setTelefono(String telefono) { this.telefono = telefono; }

    /**
     * Devuelve el correo electrónico de la persona.
     * @return correo
     */
    public String getCorreo() { return correo; }

    /**
     * Establece el correo electrónico de la persona.
     * @param correo nuevo correo
     */
    public void setCorreo(String correo) { this.correo = correo; }

    /**
     * Devuelve la dirección postal de la persona.
     * @return direccion
     */
    public String getDireccion() { return direccion; }

    /**
     * Establece la dirección postal de la persona.
     * @param direccion nueva dirección
     */
    public void setDireccion(String direccion) { this.direccion = direccion; }

    /**
     * Devuelve los datos principales de la persona.
     *
     * @return cadena con id, nombre, DNI, teléfono y correo
     */
    @Override
    public String toString() {
        return "ID: " + id + " | Nombre: " + nombre + " | DNI: " + dni +
                " | Teléfono: " + telefono + " | Correo: " + correo;
    }
}





