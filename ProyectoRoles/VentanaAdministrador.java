package vistas;

import javax.swing.*;
import java.awt.*;

public class VentanaAdministrador extends JFrame {
    
    public VentanaAdministrador(){
        
        setTitle("Administrador");
        setSize(400, 200);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        JLabel lbl = new JLabel("BIENVENIDO ADMINISTRADOR", SwingConstants.CENTER);
        
        lbl.setFont(new Font("Arial", Font.BOLD, 20));
        
        add(lbl);
    }
    
}
