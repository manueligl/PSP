import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

public class ImpresionConBlockingQueue {

    public static void main(String[] args) throws InterruptedException, ExecutionException {

        BlockingQueue<String> cola = new ArrayBlockingQueue<>(3);
        ExecutorService ejecutor = Executors.newFixedThreadPool(4);

        // Dos consumidores.
        for (int c = 1; c <= 2; c++) {
            final int idConsumidor = c;
            // La expresión lambda define una tarea Runnable
            ejecutor.execute(() -> {
                try {
                    while (true) {
                        String trabajo = cola.take();
                        if ("FIN".equals(trabajo)) {
                            System.out.println("Consumidor " + idConsumidor + " finaliza.");
                            break;
                        }
                        System.out.println("Consumidor " + idConsumidor + " imprime " + trabajo);
                        Thread.sleep(400);
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });
        }

        // Dos productores.
        Future<?>[] productores = new Future<?>[2];

        for (int p = 1; p <= 2; p++) {
            final int idProductor = p;
            // La expresión lambda define un Runnable.
            // Usamos submit() para obtener un Future y esperar su finalización.
            productores[p - 1] = ejecutor.submit(() -> {
                try {
                    for (int n = 1; n <= 4; n++) {
                        String trabajo = "P" + idProductor + "-Doc" + n;
                        cola.put(trabajo);

                        System.out.println("Productor " + idProductor + " envía " + trabajo);
                        Thread.sleep(150);
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    throw new IllegalStateException("Productor interrumpido", e);
                }
            });
        }

        // Los productores deben terminar antes de enviar FIN.
        try {
            for (Future<?> futuro : productores) {
                futuro.get();
            }

            cola.put("FIN");
            cola.put("FIN");

            ejecutor.shutdown();
            boolean terminado = ejecutor.awaitTermination(30, TimeUnit.SECONDS);

            if (terminado) {
                System.out.println("Sistema de impresión finalizado.");
            } else {
                System.out.println("El ejecutor sigue activo.");
            }
        } catch (InterruptedException | ExecutionException e) {
            ejecutor.shutdownNow();
            throw e;
        }
    }
}
