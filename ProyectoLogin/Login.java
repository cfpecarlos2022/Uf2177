package login;

import conexion.Conexion;
import principal.MenuPrincipal;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Login extends JFrame {

    private JTextField txtUsuario;
    private JPasswordField txtPassword;

    public Login() {

        setTitle("Login");

        setSize(350,200);

        setLayout(new GridLayout(3,2,5,5));

        setLocationRelativeTo(null);

        setDefaultCloseOperation(EXIT_ON_CLOSE);

        add(new JLabel("Usuario:"));

        txtUsuario = new JTextField();

        add(txtUsuario);

        add(new JLabel("Password:"));

        txtPassword =
                new JPasswordField();

        add(txtPassword);

        JButton btnLogin =
                new JButton("Entrar");

        JButton btnRegistro =
                new JButton("Registro");

        add(btnLogin);
        add(btnRegistro);

        btnLogin.addActionListener(
                e -> iniciarSesion()
        );

        btnRegistro.addActionListener(
                e -> new Registro()
        );

        setVisible(true);
    }

    private void iniciarSesion() {

        String usuario =
                txtUsuario.getText();

        String password =
                new String(
                        txtPassword.getPassword()
                );

        String sql =
        "SELECT * FROM usuarios " +
        "WHERE usuario=? " +
        "AND password=?";

        try(

            Connection con =
                    Conexion.conectar();

            PreparedStatement ps =
                    con.prepareStatement(sql);

        ){

            ps.setString(1,usuario);
            ps.setString(2,password);

            ResultSet rs =
                    ps.executeQuery();

            if(rs.next()){

                JOptionPane.showMessageDialog(
                        this,
                        "Bienvenido " +
                        rs.getString("nombre")
                );

                dispose();

                new MenuPrincipal();

            }else{

                JOptionPane.showMessageDialog(
                        this,
                        "Usuario o contraseña incorrectos"
                );
            }

        }catch(Exception e){

            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage()
            );
        }
    }
}
