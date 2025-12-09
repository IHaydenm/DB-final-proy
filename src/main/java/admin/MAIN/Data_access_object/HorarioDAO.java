package admin.MAIN.Data_access_object;
import admin.MAIN.Objects.Horario;
import java.sql.Connection;
import java.util.List;
import java.util.Optional;
public interface HorarioDAO {
    long insert(Connection conn, Horario h) throws Exception;
    void update(Connection conn, Horario h) throws Exception;
    void delete(Connection conn, long idHorario) throws Exception;
    Optional<Horario> findById(Connection conn, long idHorario) throws Exception;
    List<Horario> findByCurso(Connection conn, String clave, int secc) throws Exception;
    List<Horario> findBySalon(Connection conn, String idSalon) throws Exception;
    List<Horario> findAll(Connection conn) throws Exception;
}
