public class EjercicioClase {
    public static void main(String[] args) {
        Thread hiloA = new Thread(new TareaLetras("A"), "hilo-A");
        Thread hiloB = new Thread(new TareaLetras("B"), "hilo-B");

        hiloA.setPriority(Thread.MAX_PRIORITY);
        hiloB.setPriority(Thread.MAX_PRIORITY);


        hiloA.start();
        hiloB.start();

    }
}

class TareaLetras implements Runnable {

    private String letra;

    public TareaLetras(String letra) {
        this.letra=letra;
    }

    @Override 
    public void run() {
        for(int i = 1; i <= 20; i++) {
                System.out.println(letra);
        try {
            Thread.sleep(10);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
    
    System.out.println();

}
}