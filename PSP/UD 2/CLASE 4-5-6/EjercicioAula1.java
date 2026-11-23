public class EjercicioAula1 {

    public static void main(String[] args)
            throws InterruptedException {

        Deposito deposito = new Deposito(20);

        Thread retirador1 = new Thread(() -> {
            try {
                deposito.retirar(50);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }, "Retirador 1");

        Thread retirador2 = new Thread(() -> {
            try {
                deposito.retirar(50);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }, "Retirador 2");

        Thread ingresador1 = new Thread(() -> {
            deposito.ingresar(100);
        }, "Ingresador 1");

        Thread ingresador2 = new Thread(() -> {
            deposito.ingresar(100);
        }, "Ingresador 2");

        retirador1.start();
        retirador2.start();

        Thread.sleep(5000);

        ingresador1.start();
        ingresador2.start();

        retirador1.join();
        retirador2.join();
        ingresador1.join();
        ingresador2.join();

        System.out.println("Saldo final: " + deposito.getSaldo());
    }
}

class Deposito {

    private int saldo;

    public Deposito(int saldoInicial) {
        saldo = saldoInicial;
    }

    public synchronized void ingresar(int cantidad) {
        saldo += cantidad;

        System.out.println(Thread.currentThread().getName() + " ingresa " + cantidad
                + ". Saldo: " + saldo);

        notifyAll();
    }

    public synchronized void retirar(int cantidad)
            throws InterruptedException {

        while (saldo < cantidad) {
            System.out.println(Thread.currentThread().getName() + " espera. Saldo insuficiente: "
                    + saldo);

            wait();
        }

        saldo -= cantidad;

        System.out.println(
                Thread.currentThread().getName()
                + " retira " + cantidad
                + ". Saldo: " + saldo);
    }

    public synchronized int getSaldo() {
        return saldo;
    }
}