public class OperacionesDeposito {

    public static void main(String[] args) throws InterruptedException {

        Deposito deposito = new Deposito(20);

        Thread retirador = new Thread(() -> {
            boolean realizada = deposito.retirar(50);
            System.out.println("Retirada realizada: " + realizada);
        }, "Retirador");

        Thread ingresador = new Thread(() -> {
            deposito.ingresar(100);
        }, "Ingresador");

        retirador.start();

        Thread.sleep(1000);

        ingresador.start();
    }
}


class Deposito {

    private int saldo;

    public Deposito(int saldoInicial) {
        saldo = saldoInicial;
    }

    public synchronized void ingresar(int cantidad) {
        saldo += cantidad;
        System.out.println("Ingreso de " + cantidad + ". Saldo: " + saldo);
    }

    public synchronized boolean retirar(int cantidad) {
        if (saldo < cantidad) {
            return false;
        }

        saldo -= cantidad;
        System.out.println("Retirada de " + cantidad + ". Saldo: " + saldo);

        return true;
    }

    public synchronized int getSaldo() {
        return saldo;
    }
}