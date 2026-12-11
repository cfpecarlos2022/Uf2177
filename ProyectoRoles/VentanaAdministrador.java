package vistas;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public class VentanaAdministrador extends JFrame {

    public VentanaAdministrador() {

        setTitle("Administrador");
        setSize(500, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel lblTitulo =
                new JLabel(
                        "BIENVENIDO ADMINISTRADOR",
                        SwingConstants.CENTER);

        lblTitulo.setFont(
                new Font("Arial", Font.BOLD, 20));

        JButton btnRegistrar =
                new JButton("Registrar Cliente");

        JButton btnUsuarios =
                new JButton("Ver Usuarios");

        btnRegistrar.addActionListener(e -> {

            RegistrarCliente ventana =
                    new RegistrarCliente();

            ventana.setVisible(true);

        });

        btnUsuarios.addActionListener(e -> {

            VentanaUsuarios usuarios =
                    new VentanaUsuarios(
                            "ADMINISTRADOR");

            usuarios.setVisible(true);

        });

        JPanel panelBotones =
                new JPanel(new GridLayout(1, 2, 10, 10));

        panelBotones.add(btnRegistrar);
        panelBotones.add(btnUsuarios);

        add(lblTitulo, BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);
    }
}
