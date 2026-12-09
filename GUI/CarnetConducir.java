
package carnetconducir;

import javax.swing.JFrame;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JOptionPane;
import java.awt.FlowLayout;

public class CarnetConducir {

    public static void main(String[] args) {

        // 1. Creamos la ventana principal
        JFrame ventana = new JFrame("Comprobar carnet de conducir");

        // 2. Creamos los componentes
        JLabel etiqueta = new JLabel("Introduce tu edad:");

        JTextField campoEdad = new JTextField(10);

        JButton boton = new JButton("Comprobar edad");

        // 3. Establecemos la distribución de los elementos
        ventana.setLayout(new FlowLayout());

        // 4. Añadimos los componentes a la ventana
        ventana.add(etiqueta);
        ventana.add(campoEdad);
        ventana.add(boton);

        // 5. Programamos lo que ocurre al pulsar el botón
        boton.addActionListener(e -> {

            try {

                // Recogemos la edad escrita en el campo de texto
                int edad = Integer.parseInt(campoEdad.getText());

                // Comprobamos si es mayor o menor de edad
                if (edad >= 18) {

                    JOptionPane.showMessageDialog(
                        ventana,
                        "Enhorabuena, puedes obtener el carnet de conducir."
                    );

                } else {

                    JOptionPane.showMessageDialog(
                        ventana,
                        "Todavía no tienes 18 años. No puedes obtener el carnet de conducir."
                    );

                }

            } catch (NumberFormatException ex) {

                // Controlamos si el usuario no introduce un número
                JOptionPane.showMessageDialog(
                    ventana,
                    "Por favor, introduce una edad válida."
                );

            }

        });

        // 6. Configuramos la ventana
        ventana.setSize(400, 150);

        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        ventana.setLocationRelativeTo(null);

        ventana.setVisible(true);

    }

}
