package admin.MAIN.JDBC_DAOS;
import admin.MAIN.Data_access_object.ReservacionDAO;
import admin.MAIN.Objects.Reservacion;
import java.sql.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
public class ReservacionDaoJdbc implements ReservacionDAO {
    @Override
    public long insert(Connection conn, Reservacion r) throws Exception {
        String sql = "INSERT INTO RESERVACIONES (IDSALON, NOMBRE, FECHA, DURACION) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, r.getIdSalon());
            ps.setString(2, r.getNombre());
            ps.setTimestamp(3, Timestamp.valueOf(r.getFecha()));
            ps.setInt(4, r.getDuracion());
            ps.executeUpdate();
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) return rs.getLong(1);
        }
        return -1;
    }
    @Override
    public void deleteById(Connection conn, long id) throws Exception {
        String sql = "DELETE FROM RESERVACIONES WHERE IDRESERVACION = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, id);
            ps.executeUpdate();
        }
    }
    @Override
    public Optional<Reservacion> findById(Connection conn, long id) throws Exception {
        String sql = "SELECT IDRESERVACION, IDSALON, NOMBRE, FECHA, DURACION FROM RESERVACIONES WHERE IDRESERVACION = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return Optional.of(mapRow(rs));
        }
        return Optional.empty();
    }
    @Override
    public List<Reservacion> findAll(Connection conn) throws Exception {
        String sql = "SELECT IDRESERVACION, IDSALON, NOMBRE, FECHA, DURACION FROM RESERVACIONES";
        List<Reservacion> list = new ArrayList<>();

        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(mapRow(rs));
        }
        return list;
    }
    @Override
    public List<Reservacion> findBySalonAndRange(Connection conn, String idSalon, LocalDateTime inicio, LocalDateTime fin) throws Exception {
        String sql = 
                    "SELECT IDRESERVACION, IDSALON, NOMBRE, FECHA, DURACION " +
                    "FROM RESERVACIONES WHERE IDSALON = ? AND FECHA BETWEEN ? AND ?";
        List<Reservacion> list = new ArrayList<>();
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, idSalon);
            ps.setTimestamp(2, Timestamp.valueOf(inicio));
            ps.setTimestamp(3, Timestamp.valueOf(fin));
            ResultSet rs = ps.executeQuery();
            while (rs.next()) list.add(mapRow(rs));
        }
        return list;
    }
    @Override
    public List<Reservacion> findByDate(Connection conn, LocalDate fecha) throws Exception {
        String sql = 
                    "SELECT IDRESERVACION, IDSALON, NOMBRE, FECHA, DURACION " +
                    "FROM RESERVACIONES WHERE CAST(FECHA AS DATE) = ?";
        List<Reservacion> list = new ArrayList<>();
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setDate(1, java.sql.Date.valueOf(fecha));
            ResultSet rs = ps.executeQuery();
            while (rs.next()) list.add(mapRow(rs));
        }
        return list;
    }
    private Reservacion mapRow(ResultSet rs) throws Exception {
        Reservacion r = new Reservacion();
        r.setId(rs.getLong("IDRESERVACION"));
        r.setIdSalon(rs.getString("IDSALON"));
        r.setNombre(rs.getString("NOMBRE"));
        r.setFecha(rs.getTimestamp("FECHA").toLocalDateTime());
        r.setDuracion(rs.getInt("DURACION"));
        return r;
    }
}
