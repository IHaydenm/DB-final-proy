package admin.MAIN.Data_access_object;
import admin.MAIN.Objects.Reservacion;
import java.sql.Connection;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
public interface ReservacionDAO {
    long insert(Connection conn, Reservacion r) throws Exception;
    void deleteById(Connection conn, long id) throws Exception;
    Optional<Reservacion> findById(Connection conn, long id) throws Exception;
    List<Reservacion> findAll(Connection conn) throws Exception;
    List<Reservacion> findBySalonAndRange(Connection conn, String idSalon, LocalDateTime inicio, LocalDateTime fin) throws Exception;
    List<Reservacion> findByDate(Connection conn, LocalDate fecha) throws Exception;
}
