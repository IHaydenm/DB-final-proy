package admin.MAIN.Registries;
import admin.MAIN.Data_access_object.SalonDAO;
import admin.MAIN.JDBC_DAOS.SalonDaoJdbc;
import admin.MAIN.Objects.Salon;
import java.sql.Connection;
import admin.MAIN.Utility_DB.Utility;
import java.util.List;
import java.util.Optional; 
public class SalonRegistry {
    private final SalonDAO salonDao = new SalonDaoJdbc();
    public void addSalon(Salon s) throws Exception {
        try (Connection conn = Utility.getConnection()) {
            salonDao.insert(conn, s);
        }
    }
    public void updateSalon(Salon s) throws Exception {
        try (Connection conn = Utility.getConnection()) {
            salonDao.update(conn, s);
        }
    }
    public void deleteSalon(String idSalon) throws Exception {
        try (Connection conn = Utility.getConnection()) {
            salonDao.delete(conn, idSalon);
        }
    }
    public Optional<Salon> findSalon(String idSalon) throws Exception {
        try (Connection conn = Utility.getConnection()) {
            return salonDao.findById(conn, idSalon);
        }
    }
    public List<Salon> findAll() throws Exception {
        try (Connection conn = Utility.getConnection()) {
            return salonDao.findAll(conn);
        }
    }
    public List<Salon> findByCriteria(Integer capacidad, String tipo) throws Exception {
        try (Connection conn = Utility.getConnection()) {
            return salonDao.findByCriteria(conn, capacidad, tipo);
        }
    }
}
