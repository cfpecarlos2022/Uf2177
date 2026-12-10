package principal;

import javax.swing.*;

public class MenuPrincipal extends JFrame {

    public MenuPrincipal() {

        setTitle("Menú Principal");

        setSize(500,300);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JLabel lbl =
                new JLabel(
                "Sesión iniciada correctamente",
                SwingConstants.CENTER); // Indica la alineación horizontal del texto dentro del JLabel.

        add(lbl);

        setVisible(true);
    }
}
