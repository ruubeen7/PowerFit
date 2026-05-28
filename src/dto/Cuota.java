package dto;

/**
 * Representa el pago mensual de un socio del gimnasio PowerFit Center.
 * <p>
 * El importe indica el plan contratado: {@code 25.0 €} = Plan Básico
 * (acceso al gimnasio, actividades con extra de 8 €) y {@code 32.0 €}
 * = Plan Premium (acceso al gimnasio + todas las actividades incluidas).
 * La fecha de pago es {@code null} mientras la cuota no esté pagada.
 * </p>
 *
 * @author Rubén Fernández
 * @version 1.0
 */
public class Cuota {

    private int id;
    private int idSocio;
    private int mes;        // 1 = Enero, 2 = Febrero...
    private int anio;
    private double importe;
    private boolean pagada;
    private String fechaPago; // ponemos null si no está pagada

    /**
     * Constructor con todos los campos de la cuota.
     *
     * @param id        identificador único (generado por AUTO_INCREMENT en MySQL)
     * @param idSocio   identificador del socio al que pertenece la cuota
     * @param mes       mes de la cuota (1 = Enero, 12 = Diciembre)
     * @param anio      año de la cuota
     * @param importe   importe mensual: 25.0 = Plan Básico, 32.0 = Plan Premium
     * @param pagada    {@code true} si la cuota ya ha sido abonada
     * @param fechaPago fecha en que se realizó el pago (formato AAAA-MM-DD), o {@code null} si no está pagada
     */
    public Cuota(int id, int idSocio, int mes, int anio,
                 double importe, boolean pagada, String fechaPago) {
        this.id = id;
        this.idSocio = idSocio;
        this.mes = mes;
        this.anio = anio;
        this.importe = importe;
        this.pagada = pagada;
        this.fechaPago = fechaPago;
    }

    /** Constructor vacío necesario para algunas operaciones de la capa DAO. */
    public Cuota() {}

    /**
     * Devuelve el identificador de la cuota.
     * @return id
     */
    public int getId() { return id; }

    /**
     * Establece el identificador de la cuota.
     * @param id nuevo identificador
     */
    public void setId(int id) { this.id = id; }

    /**
     * Devuelve el identificador del socio.
     * @return idSocio
     */
    public int getIdSocio() { return idSocio; }

    /**
     * Establece el identificador del socio.
     * @param idSocio nuevo identificador de socio
     */
    public void setIdSocio(int idSocio) { this.idSocio = idSocio; }

    /**
     * Devuelve el mes de la cuota.
     * @return mes (1-12)
     */
    public int getMes() { return mes; }

    /**
     * Establece el mes de la cuota.
     * @param mes nuevo mes (1-12)
     */
    public void setMes(int mes) { this.mes = mes; }

    /**
     * Devuelve el año de la cuota.
     * @return anio
     */
    public int getAnio() { return anio; }

    /**
     * Establece el año de la cuota.
     * @param anio nuevo año
     */
    public void setAnio(int anio) { this.anio = anio; }

    /**
     * Devuelve el importe mensual de la cuota.
     * @return importe en euros (25.0 = Plan Básico, 32.0 = Plan Premium)
     */
    public double getImporte() { return importe; }

    /**
     * Establece el importe mensual de la cuota.
     * @param importe nuevo importe en euros
     */
    public void setImporte(double importe) { this.importe = importe; }

    /**
     * Indica si la cuota ha sido pagada.
     * @return {@code true} si está pagada, {@code false} si está pendiente
     */
    public boolean isPagada() { return pagada; }

    /**
     * Establece si la cuota ha sido pagada.
     * @param pagada nuevo estado de pago
     */
    public void setPagada(boolean pagada) { this.pagada = pagada; }

    /**
     * Devuelve la fecha en que se realizó el pago.
     * @return fechaPago en formato AAAA-MM-DD, o {@code null} si no está pagada
     */
    public String getFechaPago() { return fechaPago; }

    /**
     * Establece la fecha de pago de la cuota.
     * @param fechaPago nueva fecha en formato AAAA-MM-DD
     */
    public void setFechaPago(String fechaPago) { this.fechaPago = fechaPago; }

    /**
     * Devuelve el nombre del mes en texto en lugar de su número.
     * <p>
     * Por ejemplo, {@code 1} devuelve {@code "Enero"} y {@code 12} devuelve {@code "Diciembre"}.
     * </p>
     *
     * @return nombre del mes, o {@code "Mes desconocido"} si el valor está fuera de rango
     */
    // método para mostrar el mes en texto en vez de número
    public String getNombreMes() {
        String[] meses = {"", "Enero", "Febrero", "Marzo", "Abril",
                "Mayo", "Junio", "Julio", "Agosto",
                "Septiembre", "Octubre", "Noviembre", "Diciembre"};
        if (mes >= 1 && mes <= 12) return meses[mes];
        return "Mes desconocido";
    }

    /**
     * Devuelve los datos de la cuota.
     *
     * @return cadena con todos los campos de la cuota, incluyendo el nombre del mes
     */
    @Override
    public String toString() {
        return "ID: " + id +
                " | Socio ID: " + idSocio +
                " | Mes: " + getNombreMes() + " " + anio +
                " | Importe: " + importe + "€" +
                " | Pagada: " + (pagada ? "Sí" : "No") +
                (fechaPago != null ? " | Fecha pago: " + fechaPago : "");
    }
}
