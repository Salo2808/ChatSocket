package chat;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.net.Socket;

public class HiloCliente extends Thread {

    private Socket socket;

    private DataInputStream entrada;
    private DataOutputStream salida;

    private String nombre;

    public HiloCliente(Socket socket) {

        this.socket = socket;

        try {

            entrada =
                    new DataInputStream(socket.getInputStream());

            salida =
                    new DataOutputStream(socket.getOutputStream());

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public void run() {

        try {

            nombre = entrada.readUTF();

            System.out.println(nombre + " conectado");

            while (true) {

                String mensaje = entrada.readUTF();

                System.out.println(nombre + ": " + mensaje);

                for (HiloCliente cliente : Servidor.clientes) {

                    cliente.salida.writeUTF(
                            nombre + ": " + mensaje);
                }

                if (mensaje.equalsIgnoreCase("chao")) {

                    break;
                }
            }

            socket.close();

        } catch (Exception e) {

            System.out.println("Cliente desconectado");
        }
    }
}