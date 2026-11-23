import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class CalculosConPool {
    public static void main(String[] args) {
        ExecutorService ejecutor = Executors.newFixedThreadPool(2);
        try {
            Callable<Integer> tarea = new TareaCalculo(8);
            Future<Integer> futuro = ejecutor.submit(tarea);
            System.out.println("main ha enviado el cálculo.");
            int resultado = futuro.get();
            System.out.println("Resultado recibido: " + resultado);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } catch (ExecutionException e) {
            System.out.println("La tarea terminó con un error.");
        } finally {
            ejecutor.shutdown();
        }
    }
}