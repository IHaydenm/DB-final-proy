package admin.MAIN.JDBC_DAOS;
import admin.MAIN.Data_access_object.PeriodoDAO;
import admin.MAIN.Objects.Periodo;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
public class PeriodoDaoJdbc implements PeriodoDAO {

    @Override
    public void insert(Connection conn, Periodo p) throws Exception {
        String sql = "INSERT INTO PERIODOS (TITULO, FECHAINICIO, FECHAFIN) VALUES (?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, p.getTitulo());
            ps.setDate(2, Date.valueOf(p.getFechaInicio()));
            ps.setDate(3, Date.valueOf(p.getFechaFin()));
            ps.executeUpdate();
        }
    }

    @Override
    public void update(Connection conn, Periodo p) throws Exception {
        String sql =
                    "UPDATE PERIODOS SET FECHAINICIO = ?, FECHAFIN = ? " +
                    "WHERE TITULO = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setDate(1, Date.valueOf(p.getFechaInicio()));
            ps.setDate(2, Date.valueOf(p.getFechaFin()));
            ps.setString(3, p.getTitulo());
            ps.executeUpdate();
        }
    }

    @Override
    public void delete(Connection conn, String titulo) throws Exception {
        String sql = "DELETE FROM PERIODOS WHERE TITULO = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, titulo);
            ps.executeUpdate();
        }
    }

    @Override
    public Optional<Periodo> find(Connection conn, String titulo) throws Exception {
        String sql =
                    "SELECT TITULO, FECHAINICIO, FECHAFIN " +
                    "FROM PERIODOS WHERE TITULO = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, titulo);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Periodo p = new Periodo(
                            rs.getString("TITULO"),
                            rs.getDate("FECHAINICIO").toLocalDate(),
                            rs.getDate("FECHAFIN").toLocalDate()
                    );
                    return Optional.of(p);
                }
            }
        }
        return Optional.empty();
    }

    @Override
    public List<Periodo> findAll(Connection conn) throws Exception {
        String sql = "SELECT TITULO, FECHAINICIO, FECHAFIN FROM PERIODOS ORDER BY FECHAINICIO DESC";
        List<Periodo> list = new ArrayList<>();
        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Periodo p = new Periodo(
                        rs.getString("TITULO"),
                        rs.getDate("FECHAINICIO").toLocalDate(),
                        rs.getDate("FECHAFIN").toLocalDate()
                );
                list.add(p);
            }
        }
        return list;
    }
}
