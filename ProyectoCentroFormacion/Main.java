
package gestionalumnos;

import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            VentanaAlumno ventana = new VentanaAlumno();

            ventana.setVisible(true);

        });
    }
}
