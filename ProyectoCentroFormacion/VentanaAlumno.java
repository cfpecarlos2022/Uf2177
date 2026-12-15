
package gestionalumnos;

import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;

public class VentanaAlumno extends JFrame {

    private JTextField txtNombre;
    private JTextField txtApellidos;
    private JTextField txtEdad;
    private JTextField txtCurso;

    private AlumnoDAO dao = new AlumnoDAO();

    public VentanaAlumno() {

        setTitle("Insertar alumno");
        setSize(400, 300);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Creamos los campos

        txtNombre = new JTextField();
        txtApellidos = new JTextField();
        txtEdad = new JTextField();
        txtCurso = new JTextField();

        // Creamos el panel

        JPanel panel = new JPanel(new GridLayout(5, 2, 10, 10));

        panel.add(new JLabel("Nombre:"));
        panel.add(txtNombre);

        panel.add(new JLabel("Apellidos:"));
        panel.add(txtApellidos);

        panel.add(new JLabel("Edad:"));
        panel.add(txtEdad);

        panel.add(new JLabel("Curso:"));
        panel.add(txtCurso);

        JButton btnInsertar = new JButton("Insertar alumno");

        panel.add(new JLabel(""));
        panel.add(btnInsertar);

        add(panel);

        // Evento del botón

        btnInsertar.addActionListener(e -> {

            try {

                String nombre = txtNombre.getText();
                String apellidos = txtApellidos.getText();
                int edad = Integer.parseInt(txtEdad.getText());
                String curso = txtCurso.getText();

                if (nombre.trim().isEmpty()
                        || apellidos.trim().isEmpty()
                        || curso.trim().isEmpty()) {

                    JOptionPane.showMessageDialog(this,
                            "Completa todos los campos");

                    return;
                }

                dao.insertarAlumno(
                        nombre,
                        apellidos,
                        edad,
                        curso
                );

                JOptionPane.showMessageDialog(this,
                        "Alumno insertado correctamente");

                // Limpiamos los campos

                txtNombre.setText("");
                txtApellidos.setText("");
                txtEdad.setText("");
                txtCurso.setText("");

            } catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(this,
                        "La edad debe ser un número entero");

            } catch (SQLException ex) {

                JOptionPane.showMessageDialog(this,
                        "Error al insertar: " + ex.getMessage());
            }
        });
    }
}
