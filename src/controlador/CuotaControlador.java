package controlador;

import dao.CuotaDAO;
import dao.SocioDAO;
import dto.Cuota;
import excepciones.DatoInvalidoException;
import excepciones.EntidadNoEncontradaException;
import java.time.LocalDate;
import java.util.List;

/**
 * Controlador para la gestión de cuotas mensuales de los socios.
 * <p>
 * Comprueba que el socio existe, que el mes y el año sean correctos
 * y que el plan sea 1 (Básico 25€) o 2 (Premium 32€) antes de
 * guardar la cuota en la base de datos.
 * </p>
 *
 * @author Rubén Fernández
 * @version 1.0
 */
public class CuotaControlador {

    // El DAO es quien se conecta a MySQL. También incluimos el de socio porque se necesita consultar las dos tablas.
    private CuotaDAO cuotaDAO = new CuotaDAO();
    private SocioDAO socioDAO = new SocioDAO();

    /**
     * Registra una nueva cuota mensual para un socio.
     * <p>
     * Valida que el socio exista, que el mes esté entre 1 y 12, que el año
     * sea igual o mayor a 2000 y que el plan sea 1 (Básico, 25 €) o 2
     * (Premium, 32 €). Pregunta al usuario si la cuota ya está pagada y
     * establece la fecha de pago si es el caso.
     * </p>
     *
     * @param idSocio identificador del socio
     * @param mes     mes de la cuota (1-12)
     * @param anio    año de la cuota (mínimo 2000)
     * @param plan    tipo de plan: 1 = Básico (25 €), 2 = Premium (32 €)
     */
    public void registrar(int idSocio, int mes, int anio, int plan) {
        // Comprobamos que el socio existe antes de crearle una cuota
        try {
            if (socioDAO.buscarPorId(idSocio) == null)
                throw new EntidadNoEncontradaException("No existe ningún socio con ID " + idSocio);
            // Validamos que el mes y el año tengan sentido
            if (mes < 1 || mes > 12) throw new DatoInvalidoException("El mes debe estar entre 1 y 12.");
            if (anio < 2000)         throw new DatoInvalidoException("El año no es válido.");
            // Asignamos el importe según el plan elegido
            double importe;
            if (plan == 1)      importe = 25.00;
            else if (plan == 2) importe = 32.00;
            else throw new DatoInvalidoException("Plan no válido. Elige 1 o 2.");
            // Preguntamos si la cuota ya está pagada y asignamos la fecha si es así
            System.out.print("¿Está ya pagada? (s/n): ");
            boolean pagada = new java.util.Scanner(System.in).nextLine().trim().equalsIgnoreCase("s");
            String fechaPago = pagada ? LocalDate.now().toString() : null;
            cuotaDAO.insertar(new Cuota(0, idSocio, mes, anio, importe, pagada, fechaPago));
            System.out.println("✔ Cuota registrada con " + (plan == 1 ? "Plan Básico (25€)" : "Plan Premium (32€)"));
            // Capturamos cualquier error de validación y lo mostramos sin petardazo
        } catch (EntidadNoEncontradaException | DatoInvalidoException e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }


    // Llama al DAO para ver las cuotas sin pagar
    public void verPendientes() {
        cuotaDAO.cuotasPendientes();
    }

    // Llama al DAO para marcar la cuota como pagada
    public void marcarPagada(int id) {
        cuotaDAO.marcarComoPagada(id);
    }

    /**
     * Muestra el historial de cuotas de un socio concreto.
     * <p>
     * Si el socio no tiene cuotas registradas, informa al usuario.
     * </p>
     *
     * @param idSocio identificador del socio cuyo historial se consulta
     */

    public void historial(int idSocio) {
        List<Cuota> lista = cuotaDAO.historialCuotasSocio(idSocio);
        if (lista.isEmpty()) System.out.println("No tiene cuotas registradas.");
        else lista.forEach(System.out::println);
    }
}
