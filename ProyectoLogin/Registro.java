package login;

import conexion.Conexion;
import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class Registro extends JFrame {

    private JTextField txtNombre;
    private JTextField txtEmail;
    private JTextField txtUsuario;
    private JPasswordField txtPassword;

    public Registro() {

        setTitle("Registro de Usuario");

        setSize(400,300);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        setLayout(new GridLayout(5,2,5,5));

        add(new JLabel("Nombre:"));
        txtNombre = new JTextField();
        add(txtNombre);

        add(new JLabel("Email:"));
        txtEmail = new JTextField();
        add(txtEmail);

        add(new JLabel("Usuario:"));
        txtUsuario = new JTextField();
        add(txtUsuario);

        add(new JLabel("Password:"));
        txtPassword = new JPasswordField();
        add(txtPassword);

        JButton btnRegistrar =
                new JButton("Registrar");

        add(btnRegistrar);

        btnRegistrar.addActionListener(e -> registrarUsuario());

        setVisible(true);
    }

    private void registrarUsuario() {

        String nombre = txtNombre.getText();
        String email = txtEmail.getText();
        String usuario = txtUsuario.getText();
        String password =
                new String(txtPassword.getPassword());

        String sql =
        "INSERT INTO usuarios " +
        "(nombre,email,usuario,password) " +
        "VALUES (?,?,?,?)";

        try (
            Connection con =
                    Conexion.conectar();

            PreparedStatement ps =
                    con.prepareStatement(sql);
        ) {

            ps.setString(1,nombre);
            ps.setString(2,email);
            ps.setString(3,usuario);
            ps.setString(4,password);

            ps.executeUpdate();

            JOptionPane.showMessageDialog(
                    this,
                    "Usuario registrado correctamente"
            );

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error: " + ex.getMessage()
            );
        }
    }
}
