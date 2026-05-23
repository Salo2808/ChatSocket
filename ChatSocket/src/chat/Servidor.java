package chat;

import java.io.*;


import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;

public class Servidor {

    public static ArrayList<HiloCliente> clientes =
            new ArrayList<HiloCliente>();

    public static void main(String[] args) {

        try {

            ServerSocket servidor =
                    new ServerSocket(8000);

            System.out.println("Servidor iniciado...");
            System.out.println("Esperando clientes...");

            while (true) {

                Socket socket = servidor.accept();

                HiloCliente hilo =
                        new HiloCliente(socket);

                clientes.add(hilo);

                hilo.start();

                System.out.println("Cliente conectado");
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}