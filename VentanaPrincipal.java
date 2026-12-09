package ventanaprincipal;

import javax.swing.JFrame; //Crea ventana gráficas
import javax.swing.JButton; //Crea botones gráficos
import javax.swing.JLabel;
import java.awt.FlowLayout; //Gestionamos el diseño

public class VentanaPrincipal {

    
    public static void main(String[] args) {
        
        //Crear una ventana gráfica
        JFrame ventana = new JFrame("Mi primera ventana");
        
        //Crear un botón
        JButton boton = new JButton("Pulsar aquí");
        
        //Mostrar el mensaje 
        JLabel mensaje = new JLabel(" ");
        
        //Gestionar u ordenar la interfaz gráfica (Es una ventana con un botón)
        ventana.setLayout(new FlowLayout());
        
        //Agregamos un botón dentro de la ventana que nos muestre un mensaje al pulsarlo
        ventana.add(boton);
        ventana.add(mensaje);
        
        //Generamos el evento que se produce al pulsar el botón (Mostrar un mensaje)
        boton.addActionListener(e  ->{
            mensaje.setText("Hola! Has pulsado el botón.");
        });
        
        // Configurar el tamaño de la ventana
        ventana.setSize(400, 200);
        
        // Generar la 'X' para cerrar el programa
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
      
        //centra la ventana exactamente en medio de la pantalla del usuario
        ventana.setLocationRelativeTo(null);
        
        //hace que la ventana aparezca finalmente en pantalla y arranca el hilo de interfaz gráfica (EDT)
        ventana.setVisible(true);
        
    }
    
}
