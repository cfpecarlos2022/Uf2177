package vistas;

import conexion.Conexion;

import java.awt.GridLayout;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class Login extends JFrame {

    private JTextField txtUsuario;
    private JPasswordField txtPassword;
    private JButton btnLogin;

    public Login() {

        setTitle("Inicio de Sesión");
        setSize(350, 200);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLayout(new GridLayout(3, 2, 5, 5));

        add(new JLabel("Usuario:"));

        txtUsuario = new JTextField();
        add(txtUsuario);

        add(new JLabel("Contraseña:"));

        txtPassword = new JPasswordField();
        add(txtPassword);

        btnLogin = new JButton("Iniciar Sesión");

        add(new JLabel());
        add(btnLogin);

        btnLogin.addActionListener(e -> iniciarSesion());
    }

    private void iniciarSesion() {

        String usuario = txtUsuario.getText();
        String password = String.valueOf(txtPassword.getPassword());

        String sql =
                "SELECT rol FROM usuarios "
                + "WHERE usuario = ? AND password = ?";

        try (
                Connection con = Conexion.conectar();
                PreparedStatement ps = con.prepareStatement(sql);
        ) {

            ps.setString(1, usuario);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                String rol = rs.getString("rol");

                dispose();

                if (rol.equalsIgnoreCase("ADMINISTRADOR")) {

                    VentanaAdministrador admin =
                            new VentanaAdministrador();

                    admin.setVisible(true);

                } else if (rol.equalsIgnoreCase("CLIENTE")) {

                    VentanaCliente cliente =
                            new VentanaCliente();

                    cliente.setVisible(true);

                }

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Usuario o contraseña incorrectos"
                );
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error: " + e.getMessage()
            );
        }
    }
}
