public class Programa {
    public static void main(String[] args) throws InterruptedException {
        Thread hiloA = new Thread(new TareaContador(), "hilo-A");
        Thread hiloB = new Thread(new TareaContador(), "hilo-B");

        hiloA.start();
        hiloB.start();

        hiloA.join();
        hiloB.join();

        System.out.println("Todas las tareas han terminado");
    }

    static class TareaContador implements Runnable {
        @Override 
        public void run() {
            for(int i = 1; i <= 5; i++) {
                System.out.println(Thread.currentThread().getName() + " -> " + i);
            }
        }
    }
}
