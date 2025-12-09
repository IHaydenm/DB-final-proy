package admin.MAIN.Registries;
import admin.MAIN.Data_access_object.PeriodoDAO;
import admin.MAIN.JDBC_DAOS.PeriodoDaoJdbc;
import admin.MAIN.Objects.Periodo;
import admin.MAIN.Utility_DB.Utility;
import java.sql.Connection;
import java.util.List;
import java.util.Optional;
public class PeriodoRegistry {
    private final PeriodoDAO periodoDao = new PeriodoDaoJdbc();
    public void addPeriodo(Periodo p) throws Exception {
        try (Connection conn = Utility.getConnection()) {
            periodoDao.insert(conn, p);
        }
    } 
    public void updatePeriodo(Periodo p) throws Exception {
        try (Connection conn = Utility.getConnection()) {
            periodoDao.update(conn, p);
        }
    }
    public void deletePeriodo(String titulo) throws Exception {
        try (Connection conn = Utility.getConnection()) {
            periodoDao.delete(conn, titulo);
        }
    }
    public Optional<Periodo> findByTitulo(String titulo) throws Exception {
        try (Connection conn = Utility.getConnection()) {
            return periodoDao.find(conn, titulo);
        }
    }
    public List<Periodo> findAll() throws Exception {
        try (Connection conn = Utility.getConnection()) {
            return periodoDao.findAll(conn);
        }
    }
}
