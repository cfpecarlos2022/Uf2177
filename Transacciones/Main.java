
package tienda;

import conexion.Conexion;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Main {

    public static void main(String[] args) {

        // BLOQUE 1. CONEXIÓN
        Connection con = null;

        try {

            con = Conexion.conectar();

            System.out.println("Conexión ha sido establecida correctamente.");

            // BLOQUE 2. AUTOCOMMIT
            con.setAutoCommit(false);

            // BLOQUE 3. INICIAR TRANSACCIÓN
            String inicio = "START TRANSACTION";

            try (PreparedStatement ps = con.prepareStatement(inicio)) {

                ps.executeUpdate();
            }

            System.out.println("Transacción iniciada");

            // BLOQUE 4. ACTUALIZAR STOCK DEL TECLADO
            String sql = """
                         UPDATE productos
                         SET stock = stock - 2
                         WHERE id_producto = 1
                         AND stock >= 2
                         """;

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                int filas = ps.executeUpdate();

                if (filas == 0) {

                    throw new SQLException("No hay stock suficiente del teclado.");
                }

            }

            // BLOQUE 5. CONFIRMAR TRANSACCIÓN
            con.commit();

            System.out.println("Compra realizada correctamente");
            System.out.println("Stock del teclado actualizado");
            System.out.println("Transacción confirmada con COMMIT");

        } catch (SQLException e) {

            // BLOQUE 6. DESHACER TRANSACCIÓN
            try {

                if (con != null) {

                    con.rollback();

                    System.out.println("Transacción cancelada con ROLLBACK");

                }

            } catch (SQLException ex) {

                System.out.println("Error al realizar ROLLBACK: " + ex.getMessage());

            }

            System.out.println("Error: " + e.getMessage());

        } finally {

            // BLOQUE 7. CERRAR CONEXIÓN
            try {

                if (con != null) {

                    con.close();

                    System.out.println("Conexión cerrada.");

                }

            } catch (SQLException e) {

                System.out.println(e.getMessage());

            }

        }

    }

}
