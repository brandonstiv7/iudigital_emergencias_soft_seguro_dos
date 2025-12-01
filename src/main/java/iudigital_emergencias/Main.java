package iudigital_emergencias;

import iudigital_emergencias.controladores.EmergenciaController;
import iudigital_emergencias.controladores.ReporteController;
import iudigital_emergencias.dao.EmergenciaDAO;
import iudigital_emergencias.dao.ReporteDAO;
import iudigital_emergencias.entidades.Emergencia;
import iudigital_emergencias.entidades.Reporte;
import iudigital_emergencias.servicios.EmergenciaServicio;
import iudigital_emergencias.servicios.ReporteServicio;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Crear DAOs
        ReporteDAO reporteDAO = new ReporteDAO();
        EmergenciaDAO emergenciaDAO = new EmergenciaDAO();

        // Crear servicios
        ReporteServicio reporteServicio = new ReporteServicio(reporteDAO);
        EmergenciaServicio emergenciaServicio = new EmergenciaServicio(emergenciaDAO);

        // Crear controladores
        ReporteController reporteController = new ReporteController(reporteServicio);
        EmergenciaController emergenciaController = new EmergenciaController(emergenciaServicio);

        while (true) {

            System.out.println("\n=== SISTEMA DE EMERGENCIAS ===");
            System.out.println("1. Gestión de Reportes");
            System.out.println("2. Gestión de Emergencias");
            System.out.println("3. Salir");
            System.out.print("Seleccione una opción: ");
            int opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                case 1:
                    menuReportes(sc, reporteController);
                    break;

                case 2:
                    menuEmergencias(sc, emergenciaController);
                    break;

                case 3:
                    System.out.println("Saliendo del sistema...");
                    return;

                default:
                    System.out.println("Opción inválida.");
            }
        }
    }

    // ==========================================
    // SUBMENÚ DE REPORTES
    // ==========================================
    private static void menuReportes(Scanner sc, ReporteController controller) {

        while (true) {

            System.out.println("\n=== GESTIÓN DE REPORTES ===");
            System.out.println("1. Crear Reporte");
            System.out.println("2. Listar Reportes");
            System.out.println("3. Actualizar Reporte");
            System.out.println("4. Eliminar Reporte");
            System.out.println("5. Volver");
            System.out.print("Seleccione una opción: ");
            int op = sc.nextInt();
            sc.nextLine();

            switch (op) {

                case 1:
                    System.out.println("Descripción: ");
                    String desc = sc.nextLine();

                    System.out.println("ID Emergencia: ");
                    int idE = sc.nextInt();

                    System.out.println("ID Rescatista: ");
                    int idR = sc.nextInt();

                    controller.crear(desc, idE, idR);
                    break;

                case 2:
                    List<Reporte> lista = controller.listar();
                    lista.forEach(System.out::println);
                    break;

                case 3:
                    System.out.print("ID a actualizar: ");
                    int idU = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Nueva descripción: ");
                    String newDesc = sc.nextLine();

                    System.out.print("Nuevo ID Emergencia: ");
                    int newIdE = sc.nextInt();

                    System.out.print("Nuevo ID Rescatista: ");
                    int newIdR = sc.nextInt();

                    controller.actualizar(idU, newDesc, newIdE, newIdR);
                    break;

                case 4:
                    System.out.print("ID a eliminar: ");
                    int idD = sc.nextInt();
                    controller.eliminar(idD);
                    break;

                case 5:
                    return;

                default:
                    System.out.println("Opción inválida.");
            }
        }
    }

    // ==========================================
    // SUBMENÚ DE EMERGENCIAS
    // ==========================================
    private static void menuEmergencias(Scanner sc, EmergenciaController controller) {

        while (true) {

            System.out.println("\n=== GESTIÓN DE EMERGENCIAS ===");
            System.out.println("1. Crear Emergencia");
            System.out.println("2. Listar Emergencias");
            System.out.println("3. Eliminar Emergencia");
            System.out.println("4. Volver");
            System.out.print("Seleccione una opción: ");
            int op = sc.nextInt();
            sc.nextLine();

            switch (op) {

                case 1:
                    System.out.print("Descripción: ");
                    String desc = sc.nextLine();

                    System.out.print("Nivel (por ejemplo: ALTO / MEDIO / BAJO): ");
                    String nivel = sc.nextLine();

                    System.out.print("Ubicación: ");
                    String ubic = sc.nextLine();

                    controller.crear(desc, nivel, ubic);
                    break;

                case 2:
                    List<Emergencia> lista = controller.listar();
                    lista.forEach(System.out::println);
                    break;

                case 3:
                    System.out.print("ID a eliminar: ");
                    int id = sc.nextInt();
                    controller.eliminar(id);
                    break;

                case 4:
                    return;

                default:
                    System.out.println("Opción inválida.");
            }
        }
    }
}


