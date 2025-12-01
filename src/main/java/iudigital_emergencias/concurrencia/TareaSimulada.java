package iudigital_emergencias.concurrencia;

public class TareaSimulada implements Runnable {

    private final String nombreTarea;

    public TareaSimulada(String nombreTarea) {
        this.nombreTarea = nombreTarea;
    }

    @Override
    public void run() {
        System.out.println("Iniciando: " + nombreTarea + " en el hilo " + Thread.currentThread().getName());

        try {
            // Simula una tarea pesada (por ejemplo: consulta, cálculo, guardado)
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            System.out.println("La tarea fue interrumpida: " + nombreTarea);
            Thread.currentThread().interrupt();
        }

        System.out.println("Finalizando: " + nombreTarea + " en el hilo " + Thread.currentThread().getName());
    }
}
