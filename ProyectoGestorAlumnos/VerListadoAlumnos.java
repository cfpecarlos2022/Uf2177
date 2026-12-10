package interfaz;

import conexion.Conexion;
import java.awt.BorderLayout;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class VerListadoAlumnos extends JFrame {

    private JTable tabla;
    private DefaultTableModel modelo;

    public VerListadoAlumnos() {

        setTitle("Listado de Alumnos");
        setSize(600, 400);
        setLocationRelativeTo(null);

        modelo = new DefaultTableModel();

        modelo.addColumn("ID");
        modelo.addColumn("Nombre");
        modelo.addColumn("Apellidos");
        modelo.addColumn("Edad");
        modelo.addColumn("Curso");

        tabla = new JTable(modelo);

        JScrollPane scroll = new JScrollPane(tabla);

        add(scroll, BorderLayout.CENTER);

        cargarAlumnos();
    }

    private void cargarAlumnos() {

        try {

            Connection conexion = Conexion.conectar();

            String sql = "SELECT * FROM alumnos";

            Statement st = conexion.createStatement();

            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {

                modelo.addRow(new Object[]{
                    rs.getInt("id"),
                    rs.getString("nombre"),
                    rs.getString("apellidos"),
                    rs.getInt("edad"),
                    rs.getString("curso")
                });

            }

            rs.close();
            st.close();
            conexion.close();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this,
                    "Error al cargar alumnos: " + e.getMessage());

        }
    }
}
