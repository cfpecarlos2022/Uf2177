package vistas;

import java.awt.BorderLayout;
import java.awt.Font;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingConstants;

public class VentanaCliente extends JFrame {

    public VentanaCliente() {

        setTitle("Cliente");
        setSize(500, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel lblTitulo =
                new JLabel(
                        "BIENVENIDO CLIENTE",
                        SwingConstants.CENTER);

        lblTitulo.setFont(
                new Font("Arial",
                        Font.BOLD,
                        20));

        JButton btnUsuarios =
                new JButton("Ver Usuarios");

        btnUsuarios.addActionListener(e -> {

            VentanaUsuarios usuarios =
                    new VentanaUsuarios(
                            "CLIENTE");

            usuarios.setVisible(true);

        });

        add(lblTitulo, BorderLayout.CENTER);
        add(btnUsuarios, BorderLayout.SOUTH);
    }
}
