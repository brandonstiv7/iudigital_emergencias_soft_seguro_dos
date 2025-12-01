package iudigital_emergencias.servicios;

import iudigital_emergencias.concurrencia.TareaSimulada;
import org.junit.jupiter.api.Test;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class ConcurrenciaTest {

    @Test
    public void probarEjecucionConcurrente() throws InterruptedException {

        ExecutorService executor = Executors.newFixedThreadPool(3);

        // Enviamos varias tareas simuladas
        executor.execute(new TareaSimulada("Tarea A"));
        executor.execute(new TareaSimulada("Tarea B"));
        executor.execute(new TareaSimulada("Tarea C"));
        executor.execute(new TareaSimulada("Tarea D"));
        executor.execute(new TareaSimulada("Tarea E"));

        // Cerramos el executor y esperamos a que termine
        executor.shutdown();

        // Espera máxima de 10 segundos
        boolean terminado = executor.awaitTermination(10, TimeUnit.SECONDS);


        assertTrue(terminado, "Las tareas concurrentes no finalizaron correctamente");
    }
}
