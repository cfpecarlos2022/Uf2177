package interfaz;

import conexion.Conexion;
import java.awt.GridLayout;
import java.sql.Connection;
import java.sql.PreparedStatement;
import javax.swing.*;

public class IntroducirAlumno extends JFrame {

    // Campos de texto
    private JTextField txtId;
    private JTextField txtNombre;
    private JTextField txtApellidos;
    private JTextField txtEdad;
    private JTextField txtCurso;

    // Botón
    private JButton btnGuardar;

    public IntroducirAlumno() {

        // Configuración de la ventana
        setTitle("Gestión de Alumnos");
        setSize(450, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Barra de menús
        JMenuBar barraMenu = new JMenuBar();

        JMenu menuAlumnos = new JMenu("Alumnos");

        JMenuItem itemInsertar = new JMenuItem("Insertar Alumno");
        JMenuItem itemListado = new JMenuItem("Ver listado de alumnos");

        menuAlumnos.add(itemInsertar);
        menuAlumnos.add(itemListado);

        barraMenu.add(menuAlumnos);

        setJMenuBar(barraMenu);

        // Evento opción Insertar Alumno
        itemInsertar.addActionListener(e -> {

            IntroducirAlumno ventana = new IntroducirAlumno();
            ventana.setVisible(true);

            dispose();

        });

        // Evento opción Ver listado de alumnos
        itemListado.addActionListener(e -> {

            VerListadoAlumnos ventana = new VerListadoAlumnos();
            ventana.setVisible(true);

            dispose();

        });

        // Panel principal
        JPanel panel = new JPanel();

        // Distribución de los componentes
        panel.setLayout(new GridLayout(6, 2, 5, 5));

        // Campos de texto
        txtId = new JTextField();
        txtNombre = new JTextField();
        txtApellidos = new JTextField();
        txtEdad = new JTextField();
        txtCurso = new JTextField();

        // Etiquetas y componentes
        panel.add(new JLabel("ID:"));
        panel.add(txtId);

        panel.add(new JLabel("Nombre:"));
        panel.add(txtNombre);

        panel.add(new JLabel("Apellidos:"));
        panel.add(txtApellidos);

        panel.add(new JLabel("Edad:"));
        panel.add(txtEdad);

        panel.add(new JLabel("Curso:"));
        panel.add(txtCurso);

        // Botón guardar
        btnGuardar = new JButton("Guardar Alumno");

        panel.add(btnGuardar);

        // Añadir panel a la ventana
        add(panel);

        // Evento del botón
        btnGuardar.addActionListener(e -> guardarAlumno());
    }

    // Método para guardar el alumno
    public void guardarAlumno() {

        try {

            String sql = "INSERT INTO alumnos (id, nombre, apellidos, edad, curso) VALUES (?, ?, ?, ?, ?)";

            Connection conexion = Conexion.conectar();

            if (conexion == null) {

                JOptionPane.showMessageDialog(
                        this,
                        "No se pudo conectar con MySQL"
                );

                return;
            }

            PreparedStatement sentencia = conexion.prepareStatement(sql);

            sentencia.setInt(
                    1,
                    Integer.parseInt(txtId.getText())
            );

            sentencia.setString(
                    2,
                    txtNombre.getText()
            );

            sentencia.setString(
                    3,
                    txtApellidos.getText()
            );

            sentencia.setInt(
                    4,
                    Integer.parseInt(txtEdad.getText())
            );

            sentencia.setString(
                    5,
                    txtCurso.getText()
            );

            int filas = sentencia.executeUpdate();

            if (filas > 0) {

                JOptionPane.showMessageDialog(
                        this,
                        "Alumno guardado correctamente"
                );

                // Limpiar campos
                txtId.setText("");
                txtNombre.setText("");
                txtApellidos.setText("");
                txtEdad.setText("");
                txtCurso.setText("");
            }

            sentencia.close();
            conexion.close();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error: " + e.getMessage()
            );

        }
    }
}
