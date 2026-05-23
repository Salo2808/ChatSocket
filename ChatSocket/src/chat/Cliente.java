package chat;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

import java.awt.BorderLayout;
import java.awt.GridLayout;

import java.io.DataInputStream;
import java.io.DataOutputStream;

import java.net.Socket;

public class Cliente extends JFrame {

    JTextField txtNombre;
    JTextField txtMensaje;

    JTextArea area;

    JButton btnConectar;
    JButton btnEnviar;

    Socket socket;

    DataInputStream entrada;
    DataOutputStream salida;

    public Cliente() {

        setTitle("Cliente Chat");

        setSize(500, 400);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLocationRelativeTo(null);

        iniciar();

        setVisible(true);
    }

    private void iniciar() {

        JPanel superior = new JPanel();

        superior.setLayout(new GridLayout(1, 2));

        txtNombre = new JTextField();

        btnConectar = new JButton("Conectar");

        superior.add(txtNombre);

        superior.add(btnConectar);

        add(superior, BorderLayout.NORTH);

        area = new JTextArea();

        JScrollPane scroll =
                new JScrollPane(area);

        add(scroll, BorderLayout.CENTER);

        JPanel inferior = new JPanel();

        inferior.setLayout(new BorderLayout());

        txtMensaje = new JTextField();

        btnEnviar = new JButton("Enviar");

        inferior.add(txtMensaje, BorderLayout.CENTER);

        inferior.add(btnEnviar, BorderLayout.EAST);

        add(inferior, BorderLayout.SOUTH);

        btnConectar.addActionListener(e -> conectar());

        btnEnviar.addActionListener(e -> enviar());
    }

    private void conectar() {

        try {

            socket = new Socket("127.0.0.1", 8000);

            entrada =
                    new DataInputStream(socket.getInputStream());

            salida =
                    new DataOutputStream(socket.getOutputStream());

            salida.writeUTF(txtNombre.getText());

            area.append("Conectado\n");

            Thread hilo = new Thread(() -> {

                try {

                    while (true) {

                        String mensaje = entrada.readUTF();

                        area.append(mensaje + "\n");
                    }

                } catch (Exception e) {

                    area.append("Desconectado\n");
                }
            });

            hilo.start();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(null,
                    "Error al conectar");
        }
    }

    private void enviar() {

        try {

            salida.writeUTF(txtMensaje.getText());

            txtMensaje.setText("");

        } catch (Exception e) {

            JOptionPane.showMessageDialog(null,
                    "Error");
        }
    }

    public static void main(String[] args) {

        new Cliente();
    }
}