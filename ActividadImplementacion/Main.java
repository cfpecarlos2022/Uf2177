public class Main {

    public static void main(String[] args) {
        CursoDao cursoDao = new CursoDao();
        cursoDao.crearProcedimientoCursosActivos();
        cursoDao.listarCursosActivos();
    }
}
