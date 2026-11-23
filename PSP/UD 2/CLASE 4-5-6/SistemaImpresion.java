import java.util.ArrayDeque;

public class SistemaImpresion {

    public static void main(String[] args) throws InterruptedException {

        ColaTrabajos trabajos = new ColaTrabajos(3);

        Thread productor = new Thread(() -> {
            try {
                for (int i = 1; i <= 6; i++) {
                    String documento = "Documento" + i;
                    trabajos.producir(documento);
                    //Thread.sleep(150);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }, "Productor");

        Thread consumidor = new Thread(() -> {
            try {
                for (int i = 1; i <= 6; i++) {
                    String documento = trabajos.consumir();
                    System.out.println("Procesando " + documento);
                    //Thread.sleep(900);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }, "Consumidor");

        consumidor.start();
        //Thread.sleep(500);
        productor.start();

        productor.join();
        consumidor.join();

        System.out.println("Todos los documentos procesados.");
    }
}

class ColaTrabajos {

    private final ArrayDeque<String> cola = new ArrayDeque<>();
    private final int capacidad;

    public ColaTrabajos(int capacidad) {
        this.capacidad = capacidad;
    }

    public synchronized void producir(String documento) throws InterruptedException {

        while (cola.size() == capacidad) {
            System.out.println("Cola llena. Productor esperando...");
            wait();
        }

        cola.add(documento);
        System.out.println("Producido: " + documento + " | Cola: " + cola);
        notifyAll();
    }

    public synchronized String consumir() throws InterruptedException {

        while (cola.isEmpty()) {
            System.out.println("Cola vacía. Consumidor esperando...");
            wait();
        }

        String documento = cola.remove();
        System.out.println("Retirado: " + documento + " | Cola: " + cola);
        notifyAll();

        return documento;
    }
}