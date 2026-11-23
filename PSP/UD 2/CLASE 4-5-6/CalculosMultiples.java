import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class CalculosMultiples {
    public static void main(String[] args) {
        ExecutorService ejecutor = Executors.newFixedThreadPool(3);
        List<Future<Integer>> resultados = new ArrayList<>();
        try {
            for (int numero = 1; numero <= 8; numero++) {
                resultados.add(ejecutor.submit(new TareaCalculo(numero)));
            }
            for (Future<Integer> futuro : resultados) {
                Integer resultado = futuro.get();
                System.out.println("Resultado: " + resultado);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } catch (ExecutionException e) {
            System.out.println("Error en uno de los cálculos.");
        } finally {
            ejecutor.shutdown();
        }
    }
}