import java.util.concurrent.Callable;

public class TareaCalculo implements Callable<Integer> {
    private final int numero;
    public TareaCalculo(int numero) {
        this.numero = numero;
    }

    @Override
    public Integer call() throws Exception {
        System.out.println("Calculando " + numero + " en " + Thread.currentThread().getName());
        Thread.sleep(2000);
        int resultado = numero * numero;
        System.out.println("Cálculo terminado: " + numero);
        return resultado;
    }
}