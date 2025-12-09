package admin.MAIN.Registries;
import admin.MAIN.Data_access_object.CursoDAO;
import admin.MAIN.JDBC_DAOS.CursoDaoJdbc;
import admin.MAIN.Objects.Curso;
import admin.MAIN.Utility_DB.Utility;
import java.sql.Connection;
import java.util.List;
import java.util.Optional;
public class CursoRegistry {
    private final CursoDAO cursoDao = new CursoDaoJdbc();
    public void addCurso(Curso c) throws Exception {
        try (Connection conn = Utility.getConnection()) {
            cursoDao.insert(conn, c);
        }
    }
    public void updateCurso(Curso c) throws Exception {
        try (Connection conn = Utility.getConnection()) {
            cursoDao.update(conn, c);
        }
    }
    public void deleteCurso(String clave, int secc) throws Exception {
        try (Connection conn = Utility.getConnection()) {
            cursoDao.delete(conn, clave, secc);
        }
    }
    public Optional<Curso> findCurso(String clave, int secc) throws Exception {
        try (Connection conn = Utility.getConnection()) {
            return cursoDao.find(conn, clave, secc);
        }
    }
    public List<Curso> findAll() throws Exception {
        try (Connection conn = Utility.getConnection()) {
            return cursoDao.findAll(conn);
        }
    }
    public List<Curso> findByProfesor(String profesor) throws Exception {
        try (Connection conn = Utility.getConnection()) {
            return cursoDao.findByProfesor(conn, profesor);
        }
    }
}
