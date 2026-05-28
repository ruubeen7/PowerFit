import controlador.*;
import dto.*;

import java.util.HashMap;
import java.util.Scanner;

/**
 * Clase principal de la aplicación PowerFit Center.
 * <p>
 * Actúa como capa de Vista. Recoge los datos
 * introducidos por el usuario a través del teclado y los manda a los
 * controladores correspondientes sin contener lógica propia.
 * </p>
 *
 * @author Rubén Fernández
 * @version 1.0
 */
public class App {

    /**
     * Es el menú de entrada de la aplicación.
     * <p>
     * Muestra el menú principal en un bucle {@code do-while} y redirige
     * al submenú seleccionado (Socios, Actividades, Entrenadores,
     * Inscripciones, Cuotas, Reservas o Categorías). El bucle termina
     * cuando el usuario elige la opción 0 (Salir).
     * </p>
     *
     * @param args argumentos de línea de comandos (no se utilizan)
     */
    public static void main(String[] args) {

        // Scanner para leer lo que escribe el usuario por teclado, se usa un solo Scanner para toda la app
        Scanner sc = new Scanner(System.in);

        // Creamos un controlador por cada módulo, ya que ellos se encargan de toda la lógica
        // Esta app solo recoge datos del usuario y se los pasa al controlador correspondiente
        SocioControlador socioCtrl = new SocioControlador();
        ActividadControlador actividadCtrl = new ActividadControlador();
        EntrenadorControlador entrenadorCtrl = new EntrenadorControlador();
        InscripcionControlador inscripcionCtrl = new InscripcionControlador();
        CuotaControlador cuotaCtrl = new CuotaControlador();
        ReservaControlador reservaCtrl = new ReservaControlador();
        CategoriaControlador categoriaCtrl = new CategoriaControlador();

        int op;
        // hago un do-while para que el menú se muestre al menos una vez antes de comprobar si salir
        do {
            System.out.println("\n╔══════════════════════════════╗");
            System.out.println("║     POWERFIT CENTER          ║");
            System.out.println("╠══════════════════════════════╣");
            System.out.println("║ 1. Gestión de Socios         ║");
            System.out.println("║ 2. Gestión de Actividades    ║");
            System.out.println("║ 3. Gestión de Entrenadores   ║");
            System.out.println("║ 4. Gestión de Inscripciones  ║");
            System.out.println("║ 5. Gestión de Cuotas         ║");
            System.out.println("║ 6. Gestión de Reservas       ║");
            System.out.println("║ 7. Gestión de Categorías     ║");
            System.out.println("║ 0. Salir                     ║");
            System.out.println("╚══════════════════════════════╝");
            System.out.print("Elige una opción: ");
            try {
                op = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Debes introducir un número.");
                op = -1;
            }

            // Según la opción elegida abrimos el submenú correspondiente
            switch (op) {
                case 1 -> {
                    // Menu de socios
                    int opS;
                    do {
                        System.out.println("\n--- SOCIOS ---");
                        System.out.println("1. Registrar nuevo socio");
                        System.out.println("2. Listar todos (orden alfabético)");
                        System.out.println("3. Buscar socio por ID");
                        System.out.println("4. Modificar socio");
                        System.out.println("5. Eliminar socio");
                        System.out.println("0. Volver");
                        System.out.print("Opción: ");
                        try {
                            opS = Integer.parseInt(sc.nextLine().trim());
                        } catch (NumberFormatException e) {
                            System.out.println("Debes introducir un número.");
                            opS = -1;
                        }
                        switch (opS) {
                            case 1 -> {
                                // Recogemos los datos por teclado y se los pasamos al controlador
                                System.out.println("\n-- Registrar Socio --");
                                System.out.print("Nombre: ");
                                String nombre = sc.nextLine();
                                System.out.print("DNI: ");
                                String dni = sc.nextLine();
                                System.out.print("Teléfono: ");
                                String tel = sc.nextLine();
                                System.out.print("Correo: ");
                                String correo = sc.nextLine();
                                System.out.print("Dirección: ");
                                String dir = sc.nextLine();
                                socioCtrl.registrar(nombre, dni, tel, correo, dir);
                            }
                            case 2 -> socioCtrl.listar();
                            case 3 -> {
                                System.out.print("ID del socio: ");
                                try {
                                    socioCtrl.buscar(Integer.parseInt(sc.nextLine().trim()));
                                } catch (NumberFormatException e) {
                                    System.out.println("ID no válido.");
                                }
                            }
                            case 4 -> {
                                System.out.print("ID del socio a modificar: ");
                                int id;
                                try {
                                    id = Integer.parseInt(sc.nextLine().trim());
                                } catch (NumberFormatException e) {
                                    System.out.println("ID no válido.");
                                    break;
                                }
                                // Buscamos el socio primero para mostrar los valores actuales al usuario
                                Socio s = socioCtrl.buscarParaModificar(id);
                                // Si no existe cortamos aquí con break.
                                if (s == null) {
                                    System.out.println("ERROR: Socio no encontrado.");
                                    break;
                                }
                                // Mostramos el valor actual entre paréntesis para que el usuario sepa qué hay
                                System.out.print("Nuevo teléfono (actual: " + s.getTelefono() + "): ");
                                String tel = sc.nextLine();
                                System.out.print("Nuevo correo (actual: " + s.getCorreo() + "): ");
                                String correo = sc.nextLine();
                                socioCtrl.modificar(id, tel, correo);
                            }
                            case 5 -> {
                                System.out.print("ID del socio a eliminar: ");
                                try {
                                    socioCtrl.eliminar(Integer.parseInt(sc.nextLine().trim()));
                                } catch (NumberFormatException e) {
                                    System.out.println("ID no válido.");
                                }
                            }
                            case 0 -> System.out.println("Volviendo...");
                            default -> System.out.println("Opción no válida.");
                        }
                    } while (opS != 0); // Seguimos en el menú de socios hasta que el usuario elija volver
                }
                case 2 -> {
                    // Menu Actividades
                    int opA;
                    do {
                        System.out.println("\n--- ACTIVIDADES ---");
                        System.out.println("1. Añadir actividad");
                        System.out.println("2. Listar todas (orden alfabético)");
                        System.out.println("3. Buscar por categoría");
                        System.out.println("4. Modificar actividad");
                        System.out.println("5. Eliminar actividad");
                        System.out.println("6. Ordenar por precio o aforo");
                        System.out.println("7. Ver categorías en uso");
                        System.out.println("0. Volver");
                        System.out.print("Opción: ");
                        try {
                            opA = Integer.parseInt(sc.nextLine().trim());
                        } catch (NumberFormatException e) {
                            System.out.println("Debes introducir un número.");
                            opA = -1;
                        }
                        switch (opA) {
                            case 1 -> {
                                // Recogemos los datos por teclado y se los pasamos al controlador
                                System.out.println("\n-- Nueva Actividad --");
                                System.out.print("Nombre: ");
                                String nombre = sc.nextLine();
                                System.out.print("Horario: ");
                                String horario = sc.nextLine();
                                System.out.print("Duración (minutos): ");
                                int duracion;
                                // Intentamos convertir lo que escribe el usuario (que es un String) a entero
                                // Si escribe "abc" o algo que no sea un número, en vez de petarse ponemos 0 por defecto
                                try {
                                    duracion = Integer.parseInt(sc.nextLine().trim());
                                } catch (NumberFormatException e) {
                                    duracion = 0;
                                }
                                System.out.print("Aforo máximo: ");
                                int aforo;
                                // Igual que antes pero para el aforo
                                try {
                                    aforo = Integer.parseInt(sc.nextLine().trim());
                                } catch (NumberFormatException e) {
                                    aforo = 0;
                                }
                                System.out.print("Nivel: ");
                                String nivel = sc.nextLine();
                                System.out.print("Precio: ");
                                double precio;
                                // El precio es un double, así que usamos Double.parseDouble en vez de Integer.parseInt
                                // Además el replace(",", ".") cambia la coma por punto por si el usuario escribe "9,99"
                                // en vez de "9.99", porque Java solo entiende el punto como separador decimal
                                try {
                                    precio = Double.parseDouble(sc.nextLine().trim().replace(",", "."));
                                } catch (NumberFormatException e) {
                                    precio = 0;
                                }
                                // Cargamos los entrenadores de la BBDD y los mostramos para que el usuario elija
                                HashMap<Integer, String> mapEnt = new HashMap<>();
                                entrenadorCtrl.obtenerTodos().forEach(e -> mapEnt.put(e.getId(), e.getNombre()));
                                System.out.println("Entrenadores:");
                                mapEnt.forEach((id, nom) -> System.out.println("  ID: " + id + " -> " + nom));
                                System.out.print("ID entrenador: ");
                                int idEnt;
                                try {
                                    idEnt = Integer.parseInt(sc.nextLine().trim());
                                } catch (NumberFormatException e) {
                                    idEnt = -1;
                                }
                                // Cargamos las categorías de la BBDD y las mostramos para que el usuario elija
                                HashMap<Integer, String> mapCat = new HashMap<>();
                                categoriaCtrl.obtenerTodos().forEach(c -> mapCat.put(c.getId(), c.getNombre()));
                                System.out.println("Categorías:");
                                mapCat.forEach((id, nom) -> System.out.println("  ID: " + id + " -> " + nom));
                                System.out.print("ID categoría: ");
                                int idCat;
                                try {
                                    idCat = Integer.parseInt(sc.nextLine().trim());
                                } catch (NumberFormatException e) {
                                    idCat = -1;
                                }
                                // getOrDefault devuelve el nombre de la categoría o "" si el ID no existe
                                String categoria = mapCat.getOrDefault(idCat, "");
                                actividadCtrl.registrar(nombre, horario, duracion, aforo, nivel, precio, categoria, idEnt, idCat);
                            }
                            case 2 -> actividadCtrl.listar();
                            case 3 -> {
                                System.out.print("Categoría: ");
                                actividadCtrl.buscarPorCategoria(sc.nextLine());
                            }
                            case 4 -> {
                                // Recogemos los datos nuevos por teclado y se los pasamos al controlador
                                System.out.print("ID de la actividad: ");
                                int id;
                                try {
                                    id = Integer.parseInt(sc.nextLine().trim());
                                } catch (NumberFormatException e) {
                                    System.out.println("ID no válido.");
                                    break;
                                }
                                System.out.print("Nuevo horario: ");
                                String horario = sc.nextLine();
                                System.out.print("Nuevo precio: ");
                                double precio;
                                try {
                                    precio = Double.parseDouble(sc.nextLine().trim().replace(",", "."));
                                } catch (NumberFormatException e) {
                                    precio = 0;
                                }
                                System.out.print("Nuevo aforo: ");
                                int aforo;
                                try {
                                    aforo = Integer.parseInt(sc.nextLine().trim());
                                } catch (NumberFormatException e) {
                                    aforo = 0;
                                }
                                System.out.print("Nuevo nivel: ");
                                String nivel = sc.nextLine();
                                // Cargamos los entrenadores de la BBDD y los mostramos para que el usuario elija
                                HashMap<Integer, String> mapEnt = new HashMap<>();
                                entrenadorCtrl.obtenerTodos().forEach(e -> mapEnt.put(e.getId(), e.getNombre()));
                                System.out.println("Entrenadores:");
                                mapEnt.forEach((eid, nom) -> System.out.println("  ID: " + eid + " -> " + nom));
                                System.out.print("ID entrenador: ");
                                int idEnt;
                                try {
                                    idEnt = Integer.parseInt(sc.nextLine().trim());
                                } catch (NumberFormatException e) {
                                    idEnt = -1;
                                }
                                // Cargamos las categorías de la BBDD y las mostramos para que el usuario elija
                                HashMap<Integer, String> mapCat = new HashMap<>();
                                categoriaCtrl.obtenerTodos().forEach(c -> mapCat.put(c.getId(), c.getNombre()));
                                System.out.println("Categorías:");
                                mapCat.forEach((cid, nom) -> System.out.println("  ID: " + cid + " -> " + nom));
                                System.out.print("ID categoría: ");
                                int idCat;
                                try {
                                    idCat = Integer.parseInt(sc.nextLine().trim());
                                } catch (NumberFormatException e) {
                                    idCat = -1;
                                }
                                // getOrDefault devuelve el nombre de la categoría o "" si el ID no existe
                                String categoria = mapCat.getOrDefault(idCat, "");
                                actividadCtrl.modificar(id, horario, precio, aforo, nivel, idEnt, idCat, categoria);
                            }
                            case 5 -> {
                                System.out.print("ID de la actividad: ");
                                try {
                                    actividadCtrl.eliminar(Integer.parseInt(sc.nextLine().trim()));
                                } catch (NumberFormatException e) {
                                    System.out.println("ID no válido.");
                                }
                            }
                            case 6 -> {
                                System.out.println("1. Por precio  2. Por aforo");
                                System.out.print("Opción: ");
                                int ord;
                                try {
                                    ord = Integer.parseInt(sc.nextLine().trim());
                                } catch (NumberFormatException e) {
                                    ord = -1;
                                }
                                // Según la opción elegida ordenamos por precio o por aforo
                                if (ord == 1) actividadCtrl.ordenarPorPrecio();
                                else if (ord == 2) actividadCtrl.ordenarPorAforo();
                                else System.out.println("Opción no válida.");
                            }
                            case 7 -> actividadCtrl.verCategoriasEnUso();
                            case 0 -> System.out.println("Volviendo...");
                            default -> System.out.println("Opción no válida.");
                        }
                    } while (opA != 0); // Seguimos en el menú de actividades hasta que el usuario elija volver
                }
                case 3 -> {
                    // Menu Entrenadores
                    int opE;
                    do {
                        System.out.println("\n--- ENTRENADORES ---");
                        System.out.println("1. Registrar entrenador");
                        System.out.println("2. Listar entrenadores (por experiencia)");
                        System.out.println("3. Eliminar entrenador");
                        System.out.println("0. Volver");
                        System.out.print("Opción: ");
                        try {
                            opE = Integer.parseInt(sc.nextLine().trim());
                        } catch (NumberFormatException e) {
                            System.out.println("Debes introducir un número.");
                            opE = -1;
                        }
                        switch (opE) {
                            case 1 -> {
                                // Recogemos los datos por teclado y se los pasamos al controlador
                                System.out.println("\n-- Nuevo Entrenador --");
                                System.out.print("Nombre: ");
                                String nombre = sc.nextLine();
                                System.out.print("DNI: ");
                                String dni = sc.nextLine();
                                System.out.print("Teléfono: ");
                                String tel = sc.nextLine();
                                System.out.print("Correo: ");
                                String correo = sc.nextLine();
                                System.out.print("Dirección: ");
                                String dir = sc.nextLine();
                                System.out.print("Especialidad: ");
                                String esp = sc.nextLine();
                                System.out.print("Años experiencia: ");
                                int exp;
                                try {
                                    exp = Integer.parseInt(sc.nextLine().trim());
                                } catch (NumberFormatException e) {
                                    exp = 0;
                                }
                                System.out.print("Fecha incorporación (AAAA-MM-DD): ");
                                String fecha = sc.nextLine();
                                entrenadorCtrl.registrar(nombre, dni, tel, correo, dir, esp, exp, fecha);
                            }
                            case 2 -> entrenadorCtrl.listar();
                            case 3 -> {
                                System.out.print("ID del entrenador: ");
                                try {
                                    entrenadorCtrl.eliminar(Integer.parseInt(sc.nextLine().trim()));
                                } catch (NumberFormatException e) {
                                    System.out.println("ID no válido.");
                                }
                            }
                            case 0 -> System.out.println("Volviendo...");
                            default -> System.out.println("Opción no válida.");
                        }
                    } while (opE != 0); // Seguimos en el menú de entrenadores hasta que el usuario elija volver
                }
                case 4 -> {
                    // Menu de Inscripciones
                    int opI;
                    do {
                        System.out.println("\n--- INSCRIPCIONES ---");
                        System.out.println("1. Registrar inscripción");
                        System.out.println("2. Ver historial de un socio");
                        System.out.println("3. Listar todas");
                        System.out.println("4. Eliminar inscripción");
                        System.out.println("0. Volver");
                        System.out.print("Opción: ");
                        try {
                            opI = Integer.parseInt(sc.nextLine().trim());
                        } catch (NumberFormatException e) {
                            System.out.println("Debes introducir un número.");
                            opI = -1;
                        }
                        switch (opI) {
                            case 1 -> {
                                // Mostramos socios y actividades disponibles para que el usuario elija por ID
                                System.out.println("Socios disponibles:");
                                socioCtrl.obtenerTodos().forEach(s -> System.out.println("  ID: " + s.getId() + " -> " + s.getNombre()));
                                System.out.print("ID del socio: ");
                                int idSocio;
                                try {
                                    idSocio = Integer.parseInt(sc.nextLine().trim());
                                } catch (NumberFormatException e) {
                                    idSocio = -1;
                                }
                                System.out.println("Actividades disponibles:");
                                actividadCtrl.obtenerTodos().forEach(a -> System.out.println("  ID: " + a.getId() + " -> " + a.getNombre()));
                                System.out.print("ID de la actividad: ");
                                int idActividad;
                                try {
                                    idActividad = Integer.parseInt(sc.nextLine().trim());
                                } catch (NumberFormatException e) {
                                    idActividad = -1;
                                }
                                // Cargamos los entrenadores de la BBDD y los mostramos para que el usuario elija
                                HashMap<Integer, String> mapEnt = new HashMap<>();
                                entrenadorCtrl.obtenerTodos().forEach(e -> mapEnt.put(e.getId(), e.getNombre()));
                                System.out.println("Entrenadores disponibles:");
                                mapEnt.forEach((id, nom) -> System.out.println("  ID: " + id + " -> " + nom));
                                System.out.print("ID del entrenador: ");
                                int idEntrenador;
                                try {
                                    idEntrenador = Integer.parseInt(sc.nextLine().trim());
                                } catch (NumberFormatException e) {
                                    idEntrenador = -1;
                                }
                                inscripcionCtrl.registrar(idSocio, idActividad, idEntrenador, mapEnt);
                            }
                            case 2 -> {
                                System.out.print("ID del socio: ");
                                try {
                                    inscripcionCtrl.historial(Integer.parseInt(sc.nextLine().trim()));
                                } catch (NumberFormatException e) {
                                    System.out.println("ID no válido.");
                                }
                            }
                            case 3 -> inscripcionCtrl.listarTodas();
                            case 4 -> {
                                System.out.print("ID de la inscripción: ");
                                try {
                                    inscripcionCtrl.eliminar(Integer.parseInt(sc.nextLine().trim()));
                                } catch (NumberFormatException e) {
                                    System.out.println("ID no válido.");
                                }
                            }
                            case 0 -> System.out.println("Volviendo...");
                            default -> System.out.println("Opción no válida.");
                        }
                    } while (opI != 0); // Seguimos en el menú de inscripciones hasta que el usuario elija volver
                }
                case 5 -> {
                    // Menu Cuotas
                    int opC;
                    do {
                        System.out.println("\n--- CUOTAS ---");
                        System.out.println("1. Registrar cuota");
                        System.out.println("2. Ver cuotas pendientes");
                        System.out.println("3. Marcar cuota como pagada");
                        System.out.println("4. Ver historial de cuotas");
                        System.out.println("0. Volver");
                        System.out.print("Opción: ");
                        try {
                            opC = Integer.parseInt(sc.nextLine().trim());
                        } catch (NumberFormatException e) {
                            System.out.println("Debes introducir un número.");
                            opC = -1;
                        }
                        switch (opC) {
                            case 1 -> {
                                // Mostramos los socios disponibles para que el usuario elija por ID
                                System.out.println("Socios disponibles:");
                                socioCtrl.obtenerTodos().forEach(s -> System.out.println("  ID: " + s.getId() + " -> " + s.getNombre()));
                                System.out.print("ID del socio: ");
                                int idSocio;
                                try {
                                    idSocio = Integer.parseInt(sc.nextLine().trim());
                                } catch (NumberFormatException e) {
                                    idSocio = -1;
                                }
                                System.out.print("Mes (1-12): ");
                                int mes;
                                try {
                                    mes = Integer.parseInt(sc.nextLine().trim());
                                } catch (NumberFormatException e) {
                                    mes = -1;
                                }
                                System.out.print("Año: ");
                                int anio;
                                try {
                                    anio = Integer.parseInt(sc.nextLine().trim());
                                } catch (NumberFormatException e) {
                                    anio = -1;
                                }
                                System.out.println("1. Plan Básico (25€)  2. Plan Premium (32€)");
                                System.out.print("Plan: ");
                                int plan;
                                try {
                                    plan = Integer.parseInt(sc.nextLine().trim());
                                } catch (NumberFormatException e) {
                                    plan = -1;
                                }
                                cuotaCtrl.registrar(idSocio, mes, anio, plan);
                            }
                            case 2 -> cuotaCtrl.verPendientes();
                            case 3 -> {
                                System.out.print("ID de la cuota: ");
                                try {
                                    cuotaCtrl.marcarPagada(Integer.parseInt(sc.nextLine().trim()));
                                } catch (NumberFormatException e) {
                                    System.out.println("ID no válido.");
                                }
                            }
                            case 4 -> {
                                System.out.print("ID del socio: ");
                                try {
                                    cuotaCtrl.historial(Integer.parseInt(sc.nextLine().trim()));
                                } catch (NumberFormatException e) {
                                    System.out.println("ID no válido.");
                                }
                            }
                            case 0 -> System.out.println("Volviendo...");
                            default -> System.out.println("Opción no válida.");
                        }
                    } while (opC != 0); // Seguimos en el menú de cuotas hasta que el usuario elija volver
                }
                case 6 -> {
                    // Menu de Reservas
                    int opR;
                    do {
                        System.out.println("\n--- RESERVAS ---");
                        System.out.println("1. Hacer una reserva");
                        System.out.println("2. Ver reservas de un socio");
                        System.out.println("3. Cancelar una reserva");
                        System.out.println("4. Confirmar una reserva");
                        System.out.println("5. Ver cola de reservas pendientes");
                        System.out.println("0. Volver");
                        System.out.print("Opción: ");
                        try {
                            opR = Integer.parseInt(sc.nextLine().trim());
                        } catch (NumberFormatException e) {
                            System.out.println("Debes introducir un número.");
                            opR = -1;
                        }
                        switch (opR) {
                            case 1 -> {
                                // Mostramos socios y actividades disponibles para que el usuario elija por ID
                                System.out.println("Socios disponibles:");
                                socioCtrl.obtenerTodos().forEach(s -> System.out.println("  ID: " + s.getId() + " -> " + s.getNombre()));
                                System.out.print("ID del socio: ");
                                int idSocio;
                                try {
                                    idSocio = Integer.parseInt(sc.nextLine().trim());
                                } catch (NumberFormatException e) {
                                    idSocio = -1;
                                }
                                System.out.println("Actividades disponibles:");
                                actividadCtrl.obtenerTodos().forEach(a -> System.out.println("  ID: " + a.getId() + " -> " + a.getNombre() + " | " + a.getHorario()));
                                System.out.print("ID de la actividad: ");
                                int idActividad;
                                try {
                                    idActividad = Integer.parseInt(sc.nextLine().trim());
                                } catch (NumberFormatException e) {
                                    idActividad = -1;
                                }
                                System.out.print("Fecha (AAAA-MM-DD): ");
                                String fecha = sc.nextLine();
                                reservaCtrl.registrar(idSocio, idActividad, fecha);
                            }
                            case 2 -> {
                                System.out.print("ID del socio: ");
                                try {
                                    reservaCtrl.verReservasSocio(Integer.parseInt(sc.nextLine().trim()));
                                } catch (NumberFormatException e) {
                                    System.out.println("ID no válido.");
                                }
                            }
                            case 3 -> {
                                System.out.print("ID de la reserva: ");
                                try {
                                    reservaCtrl.cancelar(Integer.parseInt(sc.nextLine().trim()));
                                } catch (NumberFormatException e) {
                                    System.out.println("ID no válido.");
                                }
                            }
                            case 4 -> {
                                System.out.print("ID de la reserva: ");
                                try {
                                    reservaCtrl.confirmar(Integer.parseInt(sc.nextLine().trim()));
                                } catch (NumberFormatException e) {
                                    System.out.println("ID no válido.");
                                }
                            }
                            case 5 -> reservaCtrl.verColaPendientes();
                            case 0 -> System.out.println("Volviendo...");
                            default -> System.out.println("Opción no válida.");
                        }
                    } while (opR != 0); // Seguimos en el menú de reservas hasta que el usuario elija volver
                }
                case 7 -> {
                    // Menu de Categorias
                    int opCat;
                    do {
                        System.out.println("\n--- CATEGORÍAS ---");
                        System.out.println("1. Añadir nueva categoría");
                        System.out.println("2. Listar todas las categorías");
                        System.out.println("3. Eliminar categoría");
                        System.out.println("0. Volver");
                        System.out.print("Opción: ");
                        try {
                            opCat = Integer.parseInt(sc.nextLine().trim());
                        } catch (NumberFormatException e) {
                            System.out.println("Debes introducir un número.");
                            opCat = -1;
                        }
                        switch (opCat) {
                            case 1 -> {
                                System.out.print("Nombre: ");
                                categoriaCtrl.registrar(sc.nextLine());
                            }
                            case 2 -> categoriaCtrl.listar();
                            // Listamos primero para que el usuario vea los IDs disponibles antes de eliminar
                            case 3 -> {
                                categoriaCtrl.listar();
                                System.out.print("ID a eliminar: ");
                                try {
                                    categoriaCtrl.eliminar(Integer.parseInt(sc.nextLine().trim()));
                                } catch (NumberFormatException e) {
                                    System.out.println("ID no válido.");
                                }
                            }
                            case 0 -> System.out.println("Volviendo...");
                            default -> System.out.println("Opción no válida.");
                        }
                    } while (opCat != 0); // Seguimos en el menú de categorías hasta que el usuario elija volver
                }
                case 0 -> System.out.println("¡Hasta luego!");
                default -> System.out.println("Opción no válida.");
            }
        } while (op != 0); // Seguimos en el menú principal hasta que el usuario elija salir
    }
}
