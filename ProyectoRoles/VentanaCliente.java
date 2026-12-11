package vistas;

import javax.swing.*;
import java.awt.*;

public class VentanaCliente extends JFrame {

    public VentanaCliente(){
        
        setTitle("Cliente");
        setSize(400, 200);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
         JLabel lbl = new JLabel("BIENVENIDO CLIENTE", SwingConstants.CENTER);
         lbl.setFont(new Font("Arial", Font.BOLD, 20));
         
         add(lbl);
    }
    
}
