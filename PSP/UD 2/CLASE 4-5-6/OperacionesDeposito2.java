public class OperacionesDeposito2 {

    public static void main(String[] args)
            throws InterruptedException {

        Deposito deposito = new Deposito(20);

        Thread retirador = new Thread(() -> {
            try {
                deposito.retirar(50);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }, "Retirador");

        Thread ingresador = new Thread(() -> {
            deposito.ingresar(100);
        }, "Ingresador");

        retirador.start();

        Thread.sleep(1000);

        ingresador.start();

        retirador.join();
        ingresador.join();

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