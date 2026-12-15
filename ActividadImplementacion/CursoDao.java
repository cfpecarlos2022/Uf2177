import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class CursoDao {

    public void crearProcedimientoCursosActivos() {
        String sqlCreateProcedure =
            // TODO: Colocar aquí el CREATE PROCEDURE listar_cursos_activos
            "";

        try (Connection conn = ConexionBD.obtenerConexion();
             Statement stmt = conn.createStatement()) {

            stmt.execute("DROP PROCEDURE IF EXISTS listar_cursos_activos");
            stmt.execute(sqlCreateProcedure);
            System.out.println("Procedimiento 'listar_cursos_activos' creado correctamente.");

        } catch (SQLException e) {
            System.err.println("Error al crear el procedimiento almacenado: " + e.getMessage());
        }
    }

    public void listarCursosActivos() {
        String sqlCall = "{CALL listar_cursos_activos()}";

        try (Connection conn = ConexionBD.obtenerConexion();
             CallableStatement cstmt = conn.prepareCall(sqlCall);
             ResultSet rs = cstmt.executeQuery()) {

            System.out.println("\n--- CURSOS ACTIVOS ---");
            while (rs.next()) {
                String codigo = rs.getString("codigo");
                String titulo = rs.getString("titulo");
                int horas = rs.getInt("horas");
                double precio = rs.getDouble("precio");

                System.out.printf("%s | %s | %d h | %.2f EUR%n", codigo, titulo, horas, precio);
            }

        } catch (SQLException e) {
            System.err.println("Error al ejecutar el procedimiento almacenado: " + e.getMessage());
        }
    }
}
