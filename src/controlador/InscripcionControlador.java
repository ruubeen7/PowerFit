package controlador;

import dao.InscripcionDAO;
import dao.CuotaDAO;
import dao.SocioDAO;
import dao.ActividadDAO;
import dto.Actividad;
import dto.Inscripcion;
import excepciones.AforoMaximoException;
import excepciones.EntidadNoEncontradaException;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;

/**
 * Controlador para la gestión de inscripciones en actividades deportivas.
 * <p>
 * Coordina la lógica de negocio entre socios, actividades, entrenadores y
 * cuotas para determinar el importe a cobrar según el plan del socio
 * (Plan Premium = 0 €, Plan Básico = 8 € extra por actividad) y para
 * verificar que no se supera el aforo máximo antes de registrar la inscripción.
 * </p>
 *
 * @author Rubén Fernández
 * @version 1.0
 */
public class InscripcionControlador {

    // El DAO es quien se conecta a MySQL. También incluimos el de socio, cuota y actividad porque se necesita consultar estas tablas.
    private InscripcionDAO inscripcionDAO = new InscripcionDAO();
    private CuotaDAO cuotaDAO = new CuotaDAO();
    private SocioDAO socioDAO = new SocioDAO();
    private ActividadDAO actividadDAO = new ActividadDAO();

    /**
     * Registra la inscripción de un socio en una actividad.
     * @param idSocio          identificador del socio
     * @param idActividad      identificador de la actividad
     * @param idEntrenador     identificador del entrenador responsable
     * @param mapaEntrenadores {@link HashMap} con los entrenadores cargados desde la BD,
     *                         usado para validar sin hacer una consulta extra
     */
    public void registrar(int idSocio, int idActividad, int idEntrenador,
                          HashMap<Integer, String> mapaEntrenadores) {
        try {
            // Comprobamos si el socio no está en la base de datos,  y lanzamos nuestra
            // excepción personalizada en vez de dejar que el programa pete más adelante
            if (socioDAO.buscarPorId(idSocio) == null)
                throw new EntidadNoEncontradaException("No existe ningún socio con ID " + idSocio);
            // Usamos el HashMap que vino del main App.java para comprobar el entrenador
            // sin tener que hacer otra consulta a la BD
            if (!mapaEntrenadores.containsKey(idEntrenador))
                throw new EntidadNoEncontradaException("No existe ningún entrenador con ID " + idEntrenador);

            // Miramos cuánto pagó el socio la última vez para saber su plan:
            //   32€ = Plan Premium -> la clase es gratis (0€)
            //   25€ = Plan Básico -> cobra un extra de 8€ por actividad
            //   0 = no tiene cuota activa, avisamos por pantalla
            double ultimaCuota = cuotaDAO.obtenerUltimaCuota(idSocio);
            double importe;
            if (ultimaCuota == 32.00){
                importe = 0.00; System.out.println("Plan Premium → clase incluida (0€)"); }
            else if (ultimaCuota == 25.00) {
                importe = 8.00; System.out.println("Plan Básico → extra de 8€"); }
            else {
                importe = 0.00; System.out.println("AVISO: sin cuota activa."); }
            // Creo una variable con toda la lista y filtro con stream + lambda para
            // encontrar la actividad por ID. findFirst() devuelve un Optional,
            // orElse(null) lo convierte en null si no existe
            Actividad actividad = actividadDAO.listarTodos().stream()
                    .filter(a -> a.getId() == idActividad).findFirst().orElse(null);
            if (actividad == null)
                throw new EntidadNoEncontradaException("No existe ninguna actividad con ID " + idActividad);
            // ── Control de aforo
            // Se cuentan los inscritos actuales ( función COUNT en BD) y lo
            // comparamos con el tope. Si está llena, AforoMaximoException
            if (actividadDAO.contarInscritos(idActividad) >= actividad.getAforoMaximo())
                throw new AforoMaximoException("La actividad '" + actividad.getNombre() + "' está llena.");
            // Este método es una inserción
            // ID 0 porque la BD lo genera sola con AUTO_INCREMENT
            // La fecha es hoy (LocalDate.now()), no dejo que la la introduzca el usuario para evitar errores
            inscripcionDAO.insertar(new Inscripcion(0, idSocio, idActividad,
                    idEntrenador, LocalDate.now().toString(), importe));
            // El | une dos tipos de excepción en un solo catch (multi-catch)
        } catch (EntidadNoEncontradaException | AforoMaximoException e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }

    /**
     * Muestra el historial completo de inscripciones de un socio.
     * @param idSocio identificador del socio cuyo historial se consulta
     */
    public void historial(int idSocio) {
        // Pasamos el ID al DAO, que ejecuta un SELECT con JOIN y lo muestra línea a línea
        inscripcionDAO.historialSocio(idSocio);
    }

    /**
     * Lista todas las inscripciones registradas en la base de datos.
     */
    public void listarTodas() {
        List<Inscripcion> lista = inscripcionDAO.listarTodas();
        // Si la lista está vacía avisamos, si no recorremos e imprimimos cada inscripción
        // System.out::println es una referencia que equivale a escribir: lista.forEach(i -> System.out.println(i))
        if (lista.isEmpty()) System.out.println("No hay inscripciones.");
        else lista.forEach(System.out::println);
    }

    /**
     * Elimina una inscripción de la base de datos por su identificador.
     * <p>
     * No se comprueba si existe previamente: si el ID no existe,
     * MySQL simplemente no borrará ninguna fila sin lanzar error.
     * </p>
     *
     * @param id identificador de la inscripción a eliminar
     */
    public void eliminar(int id) {
        inscripcionDAO.eliminar(id);
    }
}
