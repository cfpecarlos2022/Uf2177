package vistas;

import conexion.Conexion;
import java.awt.GridLayout;
import java.sql.Connection;
import java.sql.PreparedStatement;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class RegistrarCliente extends JFrame {

    private JTextField txtUsuario;
    private JPasswordField txtPassword;
    private JButton btnGuardar;

    public RegistrarCliente() {

        //Configuración de la ventana de registro del cliente
        setTitle("Registrar Cliente");
        setSize(350,200);
        setLocationRelativeTo(null);

        //COnfiguramos_ (Fila, columnas, ancho(px), alto(px))
        setLayout(new GridLayout(3,2,5,5));

        // Crear campos para introducir los datos
        add(new JLabel("Usuario:"));
        txtUsuario = new JTextField();
        add(txtUsuario);

        add(new JLabel("Contraseña:"));
        txtPassword = new JPasswordField();
        add(txtPassword);

        btnGuardar = new JButton("Guardar Cliente");
        add(new JLabel());
        add(btnGuardar);

        //Creación del evento "Guardar cliente"
        btnGuardar.addActionListener(e -> registrarCliente());
    }

    //Creación del método para registrar un cliente
    private void registrarCliente() {

        String usuario = txtUsuario.getText();
        String password = String.valueOf(txtPassword.getPassword());

        String sql =
                "INSERT INTO usuarios(usuario,password,rol) " +
                "VALUES(?,?,?)";

        try (
                Connection con = Conexion.conectar();
                PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setString(1, usuario);
            ps.setString(2, password);

            // Rol fijo
            ps.setString(3, "CLIENTE");

            ps.executeUpdate();

            JOptionPane.showMessageDialog(
                    this,
                    "Cliente registrado correctamente");

            txtUsuario.setText("");
            txtPassword.setText("");

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error: " + ex.getMessage());

        }
    }
}
