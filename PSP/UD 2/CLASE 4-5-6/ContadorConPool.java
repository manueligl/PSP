import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;

public class ContadorConPool {

    public static void main(String[] args)throws InterruptedException {

        AtomicLong contador = new AtomicLong(0);
        ExecutorService ejecutor = Executors.newFixedThreadPool(3);

        Runnable tarea = () -> {
            for (int i = 0; i < 1000; i++) {
                contador.incrementAndGet();
            }
        };

        for (int i = 0; i < 3; i++) {
            ejecutor.execute(tarea);
        }

        ejecutor.shutdown();
        boolean terminado = ejecutor.awaitTermination(30, TimeUnit.SECONDS);

        if (terminado) {
            System.out.println("Valor final: " + contador.get());
        } else {
            System.out.println("El ejecutor todavía no ha terminado.");
        }
    }
}