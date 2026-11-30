import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.nio.charset.StandardCharsets;

public class ReceptorUDP {
    public static void main(String[] args) throws IOException {
        int puerto = 5000;

        // Enlazamos el socket UDP al puerto 5000.
        // El try con recursos lo cierra al salir del bloque.
        try (DatagramSocket socket = new DatagramSocket(puerto)) {
            byte[] datos = new byte[1024];

            // Preparamos el objeto que pasaremos a receive().
            // Indicamos en qué array guardar los bytes y cuántos caben como máximo.
            DatagramPacket paquete = new DatagramPacket(datos, datos.length);

            System.out.println("Esperando un aviso en el puerto " + puerto);

            // El hilo espera aquí hasta recibir un datagrama o hasta que ocurra un error.
            socket.receive(paquete);

            // Reconstruimos el texto usando solo los bytes recibidos.
            String aviso = new String(
                    paquete.getData(), 0, paquete.getLength(),
                    StandardCharsets.UTF_8);
            System.out.println("Aviso recibido: \n" + aviso);

            // Consultamos la dirección IP y el puerto de origen del datagrama.
            System.out.println("Origen: " + paquete.getAddress().getHostAddress()
                    + ", puerto " + paquete.getPort());
        }
    }
} 
