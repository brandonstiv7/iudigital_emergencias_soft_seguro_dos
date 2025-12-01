package iudigital_emergencias.concurrencia;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class EjecutarTareas {

    public static void main(String[] args) {

        // Creamos un pool de 3 hilos
        ExecutorService executor = Executors.newFixedThreadPool(3);

        System.out.println("Enviando tareas al ExecutorService...");

        // Ejecutamos varias tareas simuladas
        executor.execute(new TareaSimulada("Procesar reporte de emergencia"));
        executor.execute(new TareaSimulada("Actualizar estado del rescatista"));
        executor.execute(new TareaSimulada("Registrar nueva emergencia"));
        executor.execute(new TareaSimulada("Generar informe mensual"));
        executor.execute(new TareaSimulada("Enviar notificación al sistema"));

        System.out.println("Todas las tareas fueron enviadas. Esperando resultados...");

        // Apagamos el executor cuando termine de ejecutar las tareas
        executor.shutdown();
    }
}
