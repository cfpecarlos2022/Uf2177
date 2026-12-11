package principal;

import javax.swing.SwingUtilities;
import vistas.Login;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            Login login = new Login();
            login.setVisible(true);

        });
    }
}
