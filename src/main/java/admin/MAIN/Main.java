package admin.MAIN;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Scanner;

import admin.MAIN.Objects.Curso;
import admin.MAIN.Objects.Horario;
import admin.MAIN.Objects.Periodo;
import admin.MAIN.Objects.Reservacion;
import admin.MAIN.Objects.Salon;
import admin.MAIN.Registries.CursoRegistry;
import admin.MAIN.Registries.HorarioRegistry;
import admin.MAIN.Registries.PeriodoRegistry;
import admin.MAIN.Registries.ReservacionRegistry;
import admin.MAIN.Registries.SalonRegistry;
public class Main {
    private static final Scanner sc = new Scanner(System.in);
    private static final SalonRegistry salonRegistry = new SalonRegistry();
    private static final CursoRegistry cursoRegistry = new CursoRegistry();
    private static final PeriodoRegistry periodoRegistry = new PeriodoRegistry();
    private static final HorarioRegistry horarioRegistry = new HorarioRegistry();
    private static final ReservacionRegistry reservacionRegistry = new ReservacionRegistry();
    public static void main(String[] args) {
        System.out.println("===== Sistema de Administracion de Horarios | Reservacion de Salones =====");
        while (true) {
            showMainMenu();
            String op = sc.nextLine().trim();
            try {
                switch (op) {
                    case "1": menuSalones(); break;
                    case "2": menuCursos(); break;
                    case "3": menuPeriodos(); break;
                    case "4": menuHorarios(); break;
                    case "5": menuReservaciones(); break;
                    case "0": System.out.println("Saliendo del sistema..."); return;
                    default: System.out.println("Opción inválida."); break;
                }
            } catch (Exception e) {
                System.err.println("ERROR: " + e.getMessage());
            }
            sc.nextLine();
        }
    }
    private static void showMainMenu() {
        System.out.println("\n==== MENU PRINCIPAL ====");
        System.out.println("1. Administrar Salones");
        System.out.println("2. Administrar Cursos");
        System.out.println("3. Administrar Periodos");
        System.out.println("4. Administrar Horarios");
        System.out.println("5. Administrar Reservaciones");
        System.out.println("0. Salir");
        System.out.print("Opción: ");
    }
    private static void menuSalones() throws Exception {
        System.out.println("\n--- SALONES ---");
        System.out.println("1) Registrar salón");
        System.out.println("2) Listar salones");
        System.out.println("3) Eliminar salón");
        System.out.println("0) Volver");
        System.out.print("Opción: ");
        String op = sc.nextLine().trim();
        switch (op) {
            case "1" -> registrarSalon();
            case "2" -> listarSalones();
            case "3" -> eliminarSalon();
        }
    }
    private static void registrarSalon() throws Exception {
        System.out.print("ID salón: ");
        String id = sc.nextLine().trim();
        System.out.print("Capacidad: ");
        int cap = Integer.parseInt(sc.nextLine().trim());
        System.out.print("Tipo: ");
        String tipo = sc.nextLine().trim();
        Salon s = new Salon(id, cap, tipo);
        salonRegistry.addSalon(s);
        System.out.println("\nSalón registrado correctamente.\n");
        listarSalones(); 
    }
    private static void listarSalones() throws Exception {
        List<Salon> all = salonRegistry.findAll();
        System.out.println("========== SALONES ACTUALES ==========");
        if (all.isEmpty()) {
            System.out.println("No hay salones registrados.");
        } else {
            all.forEach(System.out::println);
        }
        System.out.println("======================================");
    }
    private static void eliminarSalon() throws Exception {
        System.out.print("ID salón a eliminar: ");
        String id = sc.nextLine().trim();
        salonRegistry.deleteSalon(id);
        System.out.println("\nSalón eliminado.\n");
        listarSalones();
    }
    private static void menuCursos() throws Exception {
        System.out.println("\n--- CURSOS ---");
        System.out.println("1) Registrar curso");
        System.out.println("2) Listar cursos");
        System.out.println("3) Eliminar curso");
        System.out.println("0) Volver");
        System.out.print("Opción: ");
        String op = sc.nextLine().trim();
        switch (op) {
            case "1" -> registrarCurso();
            case "2" -> listarCursos();
            case "3" -> eliminarCurso();
        }
    }
    private static void registrarCurso() throws Exception {
        System.out.print("Clave: ");
        String clave = sc.nextLine().trim();
        System.out.print("Sección: ");
        int secc = Integer.parseInt(sc.nextLine().trim());
        System.out.print("Título: ");
        String titulo = sc.nextLine().trim();
        System.out.print("Profesor: ");
        String prof = sc.nextLine().trim();
        System.out.print("Alumnos: ");
        int alumnos = Integer.parseInt(sc.nextLine().trim());
        Curso c = new Curso(clave, secc, titulo, prof, alumnos);
        cursoRegistry.addCurso(c);
        System.out.println("\nCurso registrado correctamente.\n");
        listarCursos();
    }
    private static void listarCursos() throws Exception {
        List<Curso> all = cursoRegistry.findAll();
        System.out.println("========== CURSOS ACTUALES ==========");
        if (all.isEmpty()) {
            System.out.println("No hay cursos registrados.");
        } else {
            all.forEach(System.out::println);
        }
        System.out.println("=====================================");
    }
    private static void eliminarCurso() throws Exception {
        System.out.print("Clave: ");
        String clave = sc.nextLine().trim();
        System.out.print("Sección: ");
        int secc = Integer.parseInt(sc.nextLine().trim());
        cursoRegistry.deleteCurso(clave, secc);
        System.out.println("\nCurso eliminado.\n");
        listarCursos();
    }
    private static void menuPeriodos() throws Exception {
        System.out.println("\n--- PERIODOS ---");
        System.out.println("1) Registrar periodo");
        System.out.println("2) Listar periodos");
        System.out.println("3) Eliminar periodo");
        System.out.println("0) Volver");
        System.out.print("Opción: ");
        String op = sc.nextLine().trim();
        switch (op) {
            case "1" -> registrarPeriodo();
            case "2" -> listarPeriodos();
            case "3" -> eliminarPeriodo();
        }
    }
    private static void registrarPeriodo() throws Exception {
        System.out.print("Título periodo: ");
        String titulo = sc.nextLine().trim();
        System.out.print("Fecha inicio (YYYY-MM-DD): ");
        LocalDate fi = LocalDate.parse(sc.nextLine().trim());
        System.out.print("Fecha fin (YYYY-MM-DD): ");
        LocalDate ff = LocalDate.parse(sc.nextLine().trim());
        Periodo p = new Periodo(titulo, fi, ff);
        periodoRegistry.addPeriodo(p);
        System.out.println("\nPeriodo registrado correctamente.\n");
        listarPeriodos();
    }
    private static void listarPeriodos() throws Exception {
        List<Periodo> all = periodoRegistry.findAll();
        System.out.println("========== PERIODOS ACTUALES ==========");
        if (all.isEmpty()) {
            System.out.println("No hay periodos registrados.");
        } else {
            all.forEach(System.out::println);
        }
        System.out.println("========================================");
    }
    private static void eliminarPeriodo() throws Exception {
        System.out.print("Título periodo: ");
        String titulo = sc.nextLine().trim();
        periodoRegistry.deletePeriodo(titulo);
        System.out.println("\nPeriodo eliminado.\n");
        listarPeriodos();
    }
    private static void menuHorarios() throws Exception {
        System.out.println("\n--- HORARIOS ---");
        System.out.println("1) Crear horario");
        System.out.println("2) Listar horarios");
        System.out.println("3) Eliminar horario (por ID)");
        System.out.println("0) Volver");
        System.out.print("Opción: ");
        String op = sc.nextLine().trim();
        switch (op) {
            case "1" -> crearHorario();
            case "2" -> listarHorarios();
            case "3" -> eliminarHorario();
        }
    }  
    private static void crearHorario() throws Exception {
    Horario h = new Horario();
        h.setId(Horario.generateId());
        System.out.print("Clave curso: ");
        h.setClave(sc.nextLine().trim());
        System.out.print("Sección: ");
        h.setSecc(Integer.parseInt(sc.nextLine().trim()));
        System.out.print("Día semana (1-7): ");
        h.setDiaSem(Integer.parseInt(sc.nextLine().trim()));
        System.out.print("Hora (0-23): ");
        h.setHora(Integer.parseInt(sc.nextLine().trim()));
        System.out.print("Minuto (0-59): ");
        h.setMinuto(Integer.parseInt(sc.nextLine().trim()));
        System.out.print("Duración (minutos): ");
        h.setDuracion(Integer.parseInt(sc.nextLine().trim()));
        System.out.print("Periodo: ");
        h.setPeriodo(sc.nextLine().trim());
        System.out.print("Semestre: ");
        h.setSemestre(Integer.parseInt(sc.nextLine().trim()));
        System.out.print("ID Salon: ");
        h.setIdSalon(sc.nextLine().trim());
        horarioRegistry.addHorario(h);
        System.out.println("\nHorario registrado correctamente.\n");
        listarHorarios();
    }
    private static void listarHorarios() throws Exception {
        List<Horario> all = horarioRegistry.findAll();
        System.out.println("========== HORARIOS ACTUALES ==========");
        if (all.isEmpty()) {
            System.out.println("No hay horarios registrados.");
        } else {
            all.forEach(System.out::println);
        }
        System.out.println("========================================");
    }
    private static void eliminarHorario() throws Exception {
        System.out.print("ID Horario a eliminar: ");
        long id = Long.parseLong(sc.nextLine().trim());
        horarioRegistry.deleteHorario(id);
        System.out.println("Horario eliminado.");
    }
    private static void menuReservaciones() throws Exception {
        System.out.println("\n--- RESERVACIONES ---");
        System.out.println("1: Crear una reservacion");
        System.out.println("2) Listar todas las reservaciones");
        System.out.println("3) Listar reservaciones por fecha");
        System.out.println("4) Eliminar reservación por ID");
        System.out.println("0) Volver");
        System.out.print("Opción: ");
        String op = sc.nextLine().trim();
        switch (op) {
            case "1" -> crearReservacion();
            case "2" -> listarReservaciones();
            case "3" -> listarReservacionesPorFecha();
            case "4" -> eliminarReservacion();
        }
    }
    private static void crearReservacion() throws Exception {
        Reservacion r = new Reservacion();
        r.setId(Reservacion.generateId());
        System.out.print("ID Salón: ");
        r.setIdSalon(sc.nextLine().trim());
        System.out.print("Nombre de la reservación: ");
        r.setNombre(sc.nextLine().trim());
        System.out.print("Fecha (YYYY-MM-DD): ");
        String fechaStr = sc.nextLine().trim();
        System.out.print("Hora (0-23): ");
        int hora = Integer.parseInt(sc.nextLine().trim());
        System.out.print("Minuto (0-59): ");
        int minuto = Integer.parseInt(sc.nextLine().trim());
        LocalDateTime fechaHora = LocalDateTime.of(
                java.time.LocalDate.parse(fechaStr),
                java.time.LocalTime.of(hora, minuto)
        );
        r.setFecha(fechaHora);
        System.out.print("Duración (minutos): ");
        r.setDuracion(Integer.parseInt(sc.nextLine().trim()));
        reservacionRegistry.insert(r);
        System.out.println("\nReservación registrada correctamente.\n");
        listarReservaciones();
    }
    private static void listarReservaciones() throws Exception {
        List<Reservacion> all = reservacionRegistry.findAll();

        System.out.println("========== TODAS LAS RESERVACIONES ==========");
        if (all == null || all.isEmpty()) {
            System.out.println("No hay reservaciones registradas.");
        } else {
            all.forEach(System.out::println);
        }
        System.out.println("==============================================");
    }
    private static void listarReservacionesPorFecha() throws Exception {
        System.out.print("Fecha (YYYY-MM-DD): ");
        LocalDate fecha = LocalDate.parse(sc.nextLine().trim());
        List<Reservacion> list = reservacionRegistry.findByDate(fecha);
        System.out.println("========== RESERVACIONES PARA " + fecha + " ==========");
        if (list == null || list.isEmpty()) {
            System.out.println("No hay reservaciones en esa fecha.");
        } else {
            list.forEach(System.out::println);
        }
        System.out.println("=======================================================");
    }
    private static void eliminarReservacion() throws Exception {
        System.out.print("ID reservación a eliminar: ");
        long id = Long.parseLong(sc.nextLine().trim());
        reservacionRegistry.delete(id);
        System.out.println("\nReservación eliminada.\n");
        listarReservaciones();
    }
}
