package dto;

// Representa el pago mensual de un socio
public class Cuota {

    private int id;
    private int idSocio;
    private int mes;        // 1 = Enero, 2 = Febrero...
    private int anio;
    private double importe;
    private boolean pagada;
    private String fechaPago; // ponemos null si no está pagada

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

    public Cuota() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getIdSocio() { return idSocio; }
    public void setIdSocio(int idSocio) { this.idSocio = idSocio; }

    public int getMes() { return mes; }
    public void setMes(int mes) { this.mes = mes; }

    public int getAnio() { return anio; }
    public void setAnio(int anio) { this.anio = anio; }

    public double getImporte() { return importe; }
    public void setImporte(double importe) { this.importe = importe; }

    public boolean isPagada() { return pagada; }
    public void setPagada(boolean pagada) { this.pagada = pagada; }

    public String getFechaPago() { return fechaPago; }
    public void setFechaPago(String fechaPago) { this.fechaPago = fechaPago; }

    // método para mostrar el mes en texto en vez de número
    public String getNombreMes() {
        String[] meses = {"", "Enero", "Febrero", "Marzo", "Abril",
                "Mayo", "Junio", "Julio", "Agosto",
                "Septiembre", "Octubre", "Noviembre", "Diciembre"};
        if (mes >= 1 && mes <= 12) return meses[mes];
        return "Mes desconocido";
    }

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