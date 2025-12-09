package admin.MAIN.Registries;
import admin.MAIN.Data_access_object.HorarioDAO;
import admin.MAIN.JDBC_DAOS.HorarioDaoJdbc;
import admin.MAIN.Objects.Horario;
import admin.MAIN.Utility_DB.Utility;
import java.sql.Connection;
import java.util.List;
import java.util.Optional;
public class HorarioRegistry {
    private final HorarioDAO horarioDao = new HorarioDaoJdbc();
    public long addHorario(Horario h) throws Exception {
        try (Connection conn = Utility.getConnection()) {
            return horarioDao.insert(conn, h);
        }
    }
    public void updateHorario(Horario h) throws Exception {
        try (Connection conn = Utility.getConnection()) {
            horarioDao.update(conn, h);
        }
    }
    public void deleteHorario(long idHorario) throws Exception {
        try (Connection conn = Utility.getConnection()) {
            horarioDao.delete(conn, idHorario);
        }
    }
    public Optional<Horario> findById(long idHorario) throws Exception {
        try (Connection conn = Utility.getConnection()) {
            return horarioDao.findById(conn, idHorario);
        }
    }
    public List<Horario> findAll() throws Exception {
        try (Connection conn = Utility.getConnection()) {
            return horarioDao.findAll(conn);
        }
    }
    public List<Horario> findByCurso(String clave, int secc) throws Exception {
        try (Connection conn = Utility.getConnection()) {
            return horarioDao.findByCurso(conn, clave, secc);
        }
    }
    public List<Horario> findBySalon(String idSalon) throws Exception {
        try (Connection conn = Utility.getConnection()) {
            return horarioDao.findBySalon(conn, idSalon);
        }
    }
}
