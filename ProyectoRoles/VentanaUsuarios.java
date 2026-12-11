package vistas;

import conexion.Conexion;

import java.awt.BorderLayout;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.swing.DefaultCellEditor;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class VentanaUsuarios extends JFrame {

    private JTable tabla;
    private DefaultTableModel modelo;
    private String rolUsuario;

    public VentanaUsuarios(String rolUsuario) {

        this.rolUsuario = rolUsuario;

        setTitle("Listado de Usuarios");
        setSize(700, 400);
        setLocationRelativeTo(null);

        crearTabla();
        cargarUsuarios();

        add(new JScrollPane(tabla), BorderLayout.CENTER);
    }

    private void crearTabla() {

        if (rolUsuario.equalsIgnoreCase("ADMINISTRADOR")) {

            modelo = new DefaultTableModel(
                    new Object[]{"ID", "Usuario", "Password", "Rol"}, 0) {

                @Override
                public boolean isCellEditable(int fila, int columna) {

                    return columna == 3;
                }
            };

        } else {

            modelo = new DefaultTableModel(
                    new Object[]{"ID", "Usuario", "Rol"}, 0) {

                @Override
                public boolean isCellEditable(int fila, int columna) {

                    return false;
                }
            };
        }

        tabla = new JTable(modelo);

        if (rolUsuario.equalsIgnoreCase("ADMINISTRADOR")) {

            JComboBox<String> comboRol = new JComboBox<>();
            comboRol.addItem("ADMINISTRADOR");
            comboRol.addItem("CLIENTE");

            tabla.getColumnModel()
                    .getColumn(3)
                    .setCellEditor(
                            new DefaultCellEditor(comboRol));

            modelo.addTableModelListener(e -> {

                int fila = e.getFirstRow();

                if (fila >= 0) {
                    actualizarRol(fila);
                }

            });
        }
    }

    private void cargarUsuarios() {

        modelo.setRowCount(0);

        String sql = "SELECT * FROM usuarios";

        try (
                Connection con = Conexion.conectar();
                PreparedStatement ps = con.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()
        ) {

            while (rs.next()) {

                if (rolUsuario.equalsIgnoreCase("ADMINISTRADOR")) {

                    modelo.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getString("usuario"),
                        rs.getString("password"),
                        rs.getString("rol")
                    });

                } else {

                    modelo.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getString("usuario"),
                        rs.getString("rol")
                    });
                }
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error al cargar usuarios: "
                    + e.getMessage());
        }
    }

    private void actualizarRol(int fila) {

        int id =
                Integer.parseInt(
                        modelo.getValueAt(fila, 0).toString());

        String nuevoRol =
                modelo.getValueAt(fila, 3).toString();

        String sql =
                "UPDATE usuarios SET rol = ? WHERE id = ?";

        try (
                Connection con = Conexion.conectar();
                PreparedStatement ps =
                        con.prepareStatement(sql)
        ) {

            ps.setString(1, nuevoRol);
            ps.setInt(2, id);

            ps.executeUpdate();

            System.out.println(
                    "Rol actualizado correctamente");

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error al actualizar rol: "
                    + e.getMessage());
        }
    }
}
