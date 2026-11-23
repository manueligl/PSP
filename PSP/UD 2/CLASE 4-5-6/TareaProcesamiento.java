public class TareaProcesamiento implements Runnable {
    
    public static void main(String[] args) {
        for (int numero = 1; numero <= 8; numero++) {
            Thread hilo = new Thread(new TareaProcesamiento(numero));
            hilo.start();
        }
    }

    private final int numero;
    public TareaProcesamiento(int numero) {
        this.numero = numero;
    }

    @Override
    public void run() {
        System.out.println("Comienza la tarea " + numero + " en " + Thread.currentThread().getName());
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return;
        }
        System.out.println("Termina la tarea " + numero + " en " + Thread.currentThread().getName());
    }
}