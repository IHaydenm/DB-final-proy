package admin.MAIN.Data_access_object;
import admin.MAIN.Objects.Periodo;
import java.sql.Connection;
import java.util.List;
import java.util.Optional;
public interface PeriodoDAO {
    void insert(Connection conn, Periodo p) throws Exception;
    void update(Connection conn, Periodo p) throws Exception;
    void delete(Connection conn, String titulo) throws Exception;
    Optional<Periodo> find(Connection conn, String titulo) throws Exception;
    List<Periodo> findAll(Connection conn) throws Exception;
}
