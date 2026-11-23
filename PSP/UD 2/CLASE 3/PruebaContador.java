public class PruebaContador {
    public static void main(String[] args) throws InterruptedException {
        Contador contador = new Contador();

        Thread hilo1 = new Thread(new TareaIncremento(contador, 25000));
        Thread hilo2 = new Thread(new TareaIncremento(contador, 25000));
        Thread hilo3 = new Thread(new TareaIncremento(contador, 25000));
        Thread hilo4 = new Thread(new TareaIncremento(contador, 25000));

        hilo1.start();
        hilo2.start();
        hilo3.start();
        hilo4.start();

        hilo1.join();
        hilo2.join();
        hilo3.join();
        hilo4.join();

        System.out.println("Valor final: " + contador.getValor());
    }
}

class Contador {
    private int valor = 0;

    public synchronized void incrementar() {
        valor++;
    }

    public synchronized int getValor() {
        return valor;
    }
}

class TareaIncremento implements Runnable {
    private Contador contador;
    private int repeticiones;

    public TareaIncremento(Contador contador, int repeticiones) {
        this.contador = contador;
        this.repeticiones = repeticiones;
    }

    @Override
    public void run() {
        for (int i = 0; i < repeticiones; i++) {
            contador.incrementar();
        }
    }
}