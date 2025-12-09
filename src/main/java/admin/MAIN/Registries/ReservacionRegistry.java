package admin.MAIN.Registries;
import admin.MAIN.Data_access_object.ReservacionDAO;
import admin.MAIN.JDBC_DAOS.ReservacionDaoJdbc;
import admin.MAIN.Objects.Reservacion;
import admin.MAIN.Utility_DB.Utility;
import java.sql.Connection;
import java.time.LocalDate; 
import java.time.LocalDateTime;
import java.util.List;
public class ReservacionRegistry {
    private final ReservacionDAO dao = new ReservacionDaoJdbc();
    public long insert(Reservacion r) throws Exception {
        try (Connection conn = Utility.getConnection()) {
            return dao.insert(conn, r);
        }
    }
    public void delete(long id) throws Exception {
        try (Connection conn = Utility.getConnection()) {
            dao.deleteById(conn, id);
        }
    }
    public Reservacion findById(long id) throws Exception {
        try (Connection conn = Utility.getConnection()) {
            return dao.findById(conn, id).orElse(null);
        }
    }
    public List<Reservacion> findAll() throws Exception {
        try (Connection conn = Utility.getConnection()) {
            return dao.findAll(conn);
        }
    }
    public List<Reservacion> findBySalonAndRange(String idSalon, LocalDateTime inicio, LocalDateTime fin) throws Exception {
        try (Connection conn = Utility.getConnection()) {
            return dao.findBySalonAndRange(conn, idSalon, inicio, fin);
        }
    }
    public List<Reservacion> findByDate(LocalDate fecha) throws Exception {
        try (Connection conn = Utility.getConnection()) {
            return dao.findByDate(conn, fecha);
        }
    }
}
