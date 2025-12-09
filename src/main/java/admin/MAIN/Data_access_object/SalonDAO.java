package admin.MAIN.Data_access_object;
import admin.MAIN.Objects.Salon;
import java.sql.Connection;
import java.util.List;
import java.util.Optional;
public interface SalonDAO {
    void insert(Connection conn, Salon salon) throws Exception;
    void update(Connection conn, Salon salon) throws Exception;
    void delete(Connection conn, String idSalon) throws Exception;
    Optional<Salon> findById(Connection conn, String idSalon) throws Exception;
    List<Salon> findAll(Connection conn) throws Exception;
    List<Salon> findByCriteria(Connection conn, Integer capacidad, String tipo) throws Exception;
}
