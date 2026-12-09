package accesoevento;

import javax.swing.JFrame;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JOptionPane;
import java.awt.FlowLayout;

public class AccesoEvento {

    public static void main(String[] args) {

        // 1. Creamos la ventana principal
        JFrame ventana = new JFrame("Control de acceso al concierto");

        // 2. Creamos los componentes
        JLabel etiqueta = new JLabel("Introduce tu edad:");
        JTextField campoEdad = new JTextField(10);

        JButton boton = new JButton("Comprobar acceso");

        // 3. Establecemos la distribución de los elementos
        ventana.setLayout(new FlowLayout());

        // 4. Añadimos los componentes a la ventana
        ventana.add(etiqueta);
        ventana.add(campoEdad);
        ventana.add(boton);

        // 5. Programamos lo que ocurre al pulsar el botón
        boton.addActionListener(e -> {

            try {
                int edad = Integer.parseInt(campoEdad.getText());

                if (edad >= 16) {
                    JOptionPane.showMessageDialog(
                            ventana,
                            "Puedes acceder al concierto. ¡Disfruta del evento!"
                    );
                } else {
                    JOptionPane.showMessageDialog(
                            ventana,
                            "No tienes la edad mínima de 16 años para acceder."
                    );

                }

            } catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(
                        ventana,
                        "Por favor, introduce una edad válida."
                );
            }

        });

        // 6. Configuramos la ventana
        ventana.setSize(400, 150);

        ventana.setLocationRelativeTo(null);

        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        ventana.setVisible(true);

    }

}
