package principal;

import interfaz.IntroducirAlumno;
import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            IntroducirAlumno ventana = new IntroducirAlumno();

            ventana.setVisible(true);

        });

    }
}
