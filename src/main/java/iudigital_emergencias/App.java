package iudigital_emergencias;

import iudigital_emergencias.controladores.EmergenciaController;
import iudigital_emergencias.controladores.ReporteController;
import iudigital_emergencias.controladores.RescatistaController;
import iudigital_emergencias.dao.EmergenciaDAO;
import iudigital_emergencias.dao.ReporteDAO;
import iudigital_emergencias.dao.RescatistaDAO;
import iudigital_emergencias.entidades.Emergencia;
import iudigital_emergencias.entidades.Reporte;
import iudigital_emergencias.entidades.Rescatista;
import iudigital_emergencias.servicios.EmergenciaServicio;
import iudigital_emergencias.servicios.ReporteServicio;
import iudigital_emergencias.servicios.RescatistaServicio;

import java.util.List;
import java.util.Scanner;

public class App {

    private static final Scanner sc = new Scanner(System.in);

    // Controladores globales
    private static EmergenciaController emergenciaController;
    private static RescatistaController rescatistaController;
    private static ReporteController reporteController;

    public static void main(String[] args) {

        inicializarSistema();

        int opcion;

        do {
            mostrarMenuPrincipal();
            opcion = leerEntero("Seleccione una opción: ");

            switch (opcion) {
                case 1 -> menuEmergencias();
                case 2 -> menuRescatistas();
                case 3 -> menuReportes();
                case 0 -> System.out.println("Saliendo del sistema...");
                default -> System.out.println("Opción no válida.");
            }

        } while (opcion != 0);
    }

    // -----------------------------------------------------------------
    // Inicialización de controladores y DAOs
    // -----------------------------------------------------------------

    private static void inicializarSistema() {
        EmergenciaDAO emergenciaDAO = new EmergenciaDAO();
        RescatistaDAO rescatistaDAO = new RescatistaDAO();
        ReporteDAO reporteDAO = new ReporteDAO();

        EmergenciaServicio emergenciaServicio = new EmergenciaServicio(emergenciaDAO);
        RescatistaServicio rescatistaServicio = new RescatistaServicio(rescatistaDAO);
        ReporteServicio reporteServicio = new ReporteServicio(reporteDAO);

        emergenciaController = new EmergenciaController(emergenciaServicio);
        rescatistaController = new RescatistaController(rescatistaServicio);
        reporteController = new ReporteController(reporteServicio);
    }

    // -----------------------------------------------------------------
    // MENÚ PRINCIPAL
    // -----------------------------------------------------------------

    private static void mostrarMenuPrincipal() {
        System.out.println("\n=====================================");
        System.out.println("   SISTEMA DE EMERGENCIAS MÉDICAS");
        System.out.println("=====================================");
        System.out.println("1. Gestionar emergencias");
        System.out.println("2. Gestionar rescatistas");
        System.out.println("3. Gestionar reportes");
        System.out.println("0. Salir");
    }

    // -----------------------------------------------------------------
    // MENÚ EMERGENCIAS
    // -----------------------------------------------------------------

    private static void menuEmergencias() {
        System.out.println("\n--- Gestión de Emergencias ---");
        System.out.println("1. Registrar emergencia");
        System.out.println("2. Listar emergencias");
        System.out.println("3. Eliminar emergencia");
        System.out.println("0. Volver");

        int op = leerEntero("Seleccione una opción: ");

        switch (op) {
            case 1 -> registrarEmergencia();
            case 2 -> listarEmergencias();
            case 3 -> eliminarEmergencia();
            case 0 -> { }
            default -> System.out.println("Opción no válida.");
        }
    }

    private static void registrarEmergencia() {
        System.out.println("\n--- Registrar Emergencia ---");
        String desc = leerTexto("Descripción: ");
        String nivel = leerTexto("Nivel (critico, grave, moderado, leve): ");
        String ubic = leerTexto("Ubicación: ");

        Emergencia em = emergenciaController.crear(desc, nivel, ubic);
        System.out.println("✔ Emergencia registrada con ID: " + em.getId());
    }

    private static void listarEmergencias() {
        System.out.println("\n--- Emergencias Registradas ---");
        List<Emergencia> lista = emergenciaController.listar();

        if (lista.isEmpty()) {
            System.out.println("No hay emergencias registradas.");
            return;
        }

        lista.forEach(System.out::println);
    }

    private static void eliminarEmergencia() {
        listarEmergencias();
        int id = leerEntero("\nID de la emergencia a eliminar: ");

        if (emergenciaController.eliminar(id)) {
            System.out.println("✔ Emergencia eliminada.");
        } else {
            System.out.println("✖ No existe una emergencia con ese ID.");
        }
    }

    // -----------------------------------------------------------------
    // MENÚ RESCATISTAS
    // -----------------------------------------------------------------

    private static void menuRescatistas() {
        System.out.println("\n--- Gestión de Rescatistas ---");
        System.out.println("1. Registrar rescatista");
        System.out.println("2. Listar rescatistas");
        System.out.println("3. Eliminar rescatista");
        System.out.println("0. Volver");

        int op = leerEntero("Seleccione una opción: ");

        switch (op) {
            case 1 -> registrarRescatista();
            case 2 -> listarRescatistas();
            case 3 -> eliminarRescatista();
            case 0 -> { }
            default -> System.out.println("Opción no válida.");
        }
    }

    private static void registrarRescatista() {
        System.out.println("\n--- Registrar Rescatista ---");
        String nombre = leerTexto("Nombre: ");
        String rol = leerTexto("Rol (médico, paramédico, conductor): ");
        int exp = leerEntero("Años de experiencia: ");

        Rescatista r = rescatistaController.crear(nombre, rol, exp);
        System.out.println("✔ Rescatista registrado con ID: " + r.getId());
    }

    private static void listarRescatistas() {
        System.out.println("\n--- Rescatistas Registrados ---");
        List<Rescatista> lista = rescatistaController.listar();

        if (lista.isEmpty()) {
            System.out.println("No hay rescatistas registrados.");
            return;
        }

        lista.forEach(System.out::println);
    }

    private static void eliminarRescatista() {
        listarRescatistas();
        int id = leerEntero("\nID del rescatista a eliminar: ");

        if (rescatistaController.eliminar(id)) {
            System.out.println("✔ Rescatista eliminado.");
        } else {
            System.out.println("✖ No existe un rescatista con ese ID.");
        }
    }

    // -----------------------------------------------------------------
    // MENÚ REPORTES
    // -----------------------------------------------------------------

    private static void menuReportes() {
        System.out.println("\n--- Gestión de Reportes ---");
        System.out.println("1. Crear reporte");
        System.out.println("2. Listar reportes");
        System.out.println("3. Eliminar reporte");
        System.out.println("0. Volver");

        int op = leerEntero("Seleccione una opción: ");

        switch (op) {
            case 1 -> crearReporte();
            case 2 -> listarReportes();
            case 3 -> eliminarReporte();
            case 0 -> { }
            default -> System.out.println("Opción no válida.");
        }
    }

    private static void crearReporte() {
        System.out.println("\n--- Crear Reporte ---");

        listarEmergencias();
        int idEmergencia = leerEntero("ID de la emergencia: ");

        listarRescatistas();
        int idRescatista = leerEntero("ID del rescatista: ");

        String desc = leerTexto("Descripción del reporte: ");

        Reporte r = reporteController.crear(desc, idEmergencia, idRescatista);
        System.out.println("✔ Reporte creado con ID: " + r.getId());
    }

    private static void listarReportes() {
        System.out.println("\n--- Reportes Registrados ---");
        List<Reporte> lista = reporteController.listar();

        if (lista.isEmpty()) {
            System.out.println("No hay reportes registrados.");
            return;
        }

        lista.forEach(System.out::println);
    }

    private static void eliminarReporte() {
        listarReportes();
        int id = leerEntero("\nID del reporte a eliminar: ");

        if (reporteController.eliminar(id)) {
            System.out.println("✔ Reporte eliminado.");
        } else {
            System.out.println("✖ No existe un reporte con ese ID.");
        }
    }

    // -----------------------------------------------------------------
    // Utilidades para leer datos
    // -----------------------------------------------------------------

    private static int leerEntero(String mensaje) {
        System.out.print(mensaje);
        while (!sc.hasNextInt()) {
            System.out.print("Ingrese un número válido: ");
            sc.next();
        }
        return sc.nextInt();
    }

    private static String leerTexto(String mensaje) {
        System.out.print(mensaje);
        sc.nextLine();
        return sc.nextLine();
    }
}



