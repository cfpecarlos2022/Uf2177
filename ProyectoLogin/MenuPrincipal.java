package principal;

import conexion.Conexion;
import java.awt.BorderLayout;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JFrame;
import javax.swing.JScrollPane; //Crear un barra de scroll para subir o bajar en el listado de usuarios
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class MenuPrincipal extends JFrame {

    private JTable tabla;
    private DefaultTableModel modelo;

    public MenuPrincipal() {

        setTitle("Menú Principal");

        setSize(700, 400);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(EXIT_ON_CLOSE);

        setLayout(new BorderLayout());

        modelo = new DefaultTableModel();

        modelo.addColumn("ID");
        modelo.addColumn("Nombre");
        modelo.addColumn("Email");
        modelo.addColumn("Usuario");

        tabla = new JTable(modelo);

        JScrollPane scroll = new JScrollPane(tabla);

        add(scroll, BorderLayout.CENTER);

        cargarUsuarios();

        setVisible(true);
    }

    private void cargarUsuarios() {

        String sql =
                "SELECT id, nombre, email, usuario "
                + "FROM usuarios";

        try (
                Connection con = Conexion.conectar();
                PreparedStatement ps = con.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {

            modelo.setRowCount(0);

            while (rs.next()) {

                Object[] fila = {

                    rs.getInt("id"),
                    rs.getString("nombre"),
                    rs.getString("email"),
                    rs.getString("usuario")

                };

                modelo.addRow(fila);
            }

        } catch (Exception e) {

            System.out.println(
                    "Error al cargar usuarios: "
                    + e.getMessage()
            );
        }
    }
}
