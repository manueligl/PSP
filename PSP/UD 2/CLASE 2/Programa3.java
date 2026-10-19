public class Programa3 {
    public static void main(String[] args) throws InterruptedException {
        Thread hiloA = new Thread(new TareaEspera(), "hilo-A");
        Thread hiloB = new Thread(new TareaTrabajo(), "hilo-B");
        hiloA.start();
        hiloB.start();
        Thread.sleep(1000);
        hiloA.join();
        hiloB.join();
        System.out.println("Fin.");
    }
}

class TareaEspera implements Runnable {
    @Override
    public void run() {
        try {
            Thread.sleep(10000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}

class TareaTrabajo implements Runnable {
    @Override
    public void run() {
        try {
            for (int i = 1; i <= 20; i++) {
                double resultado = Math.sqrt(i);
                Thread.sleep(500);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}