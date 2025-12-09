package admin.MAIN.Data_access_object;
import java.util.List;
import java.util.Optional;
import java.sql.Connection;

import admin.MAIN.Objects.Curso;
public interface CursoDAO {
    long insert(Connection conn, Curso c) throws Exception;
    void update(Connection conn, Curso c) throws Exception;
    void delete(Connection conn, String clave, int secc) throws Exception;
    Optional<Curso> find(Connection conn, String clave, int secc) throws Exception;
    List<Curso> findAll(Connection conn) throws Exception;
    List<Curso> findByProfesor(Connection conn, String profesor) throws Exception;
}
