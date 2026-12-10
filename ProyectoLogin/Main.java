package main;

import javax.swing.SwingUtilities;
import login.Login;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            new Login();

        });
    }
}
