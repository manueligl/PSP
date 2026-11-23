import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class ProcesarConPool {
    public static void main(String[] args) {
        ExecutorService ejecutor = Executors.newFixedThreadPool(4);
        for (int numero = 1; numero <= 8; numero++) {
            Runnable tarea = new TareaProcesamiento(numero);
            ejecutor.execute(tarea);
        }
        ejecutor.shutdown();
        System.out.println("main ha solicitado el cierre.");

        try {
            boolean terminado = ejecutor.awaitTermination(30, TimeUnit.SECONDS);
            if(terminado) {
                System.out.println("Todas las tareas han terminado.");
            } else {
                System.out.println("El ejecutor no ha terminado en 30 segundos.");
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("main ha sido interrumpido mientras esperaba.");
        }
    }
}
