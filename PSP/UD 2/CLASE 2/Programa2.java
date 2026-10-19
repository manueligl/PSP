public class Programa2 {
    public static void main(String[] args) {
        Thread hilo = new Thread(new TareaLenta(), "trabajador");
        hilo.start();
        System.out.println("Termina main.");
    }
}

 class TareaLenta implements Runnable {
    @Override 
    public void run() {
        try {
            for(int i = 1; i <= 5; i++) {
                System.out.println(Thread.currentThread().getName() + " -> " + i);
                Thread.sleep(1000);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
    }
