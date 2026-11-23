import java.util.ArrayDeque;

public class SistemaImpresionMultiple {

    public static void main(String[] args) throws InterruptedException {

        ColaTrabajos cola = new ColaTrabajos(3);

        Runnable tareaProductor = () -> {
            try {
                for (int i = 1; i <= 4; i++) {
                    String documento = Thread.currentThread().getName() + "-Documento" + i;
                    cola.producir(documento);
                    Thread.sleep(150);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        };

        Runnable tareaConsumidor = () -> {
            try {
                while (true) {
                    String documento = cola.consumir();

                    if (documento.equals("FIN")) {
                        break;
                    }

                    System.out.println(Thread.currentThread().getName() + " procesa " + documento);
                    Thread.sleep(600);
                }

                System.out.println(Thread.currentThread().getName() + " finaliza.");

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        };

        Thread productor1 = new Thread(tareaProductor, "Productor1");
        Thread productor2 = new Thread(tareaProductor, "Productor2");

        Thread consumidor1 = new Thread(tareaConsumidor, "Consumidor1");
        Thread consumidor2 = new Thread(tareaConsumidor, "Consumidor2");

        consumidor1.start();
        consumidor2.start();

        productor1.start();
        productor2.start();

        // Esperamos a que terminen los productores.
        productor1.join();
        productor2.join();

        // Enviamos una señal FIN por consumidor.
        cola.producir("FIN");
        cola.producir("FIN");

        // Esperamos a que terminen los consumidores.
        consumidor1.join();
        consumidor2.join();

        System.out.println("Sistema de impresión finalizado.");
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
            System.out.println("Cola llena. " + Thread.currentThread().getName() + " esperando...");
            wait();
        }

        cola.add(documento);

        System.out.println(Thread.currentThread().getName()
                + " produce " + documento + " | Cola: " + cola);

        notifyAll();
    }

    public synchronized String consumir() throws InterruptedException {

        while (cola.isEmpty()) {
            System.out.println("Cola vacía. " + Thread.currentThread().getName() + " esperando...");
            wait();
        }

        String documento = cola.remove();

        System.out.println(Thread.currentThread().getName()
                + " retira " + documento + " | Cola: " + cola);

        notifyAll();

        return documento;
    }
}