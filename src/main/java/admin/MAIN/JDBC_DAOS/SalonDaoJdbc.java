package admin.MAIN.JDBC_DAOS;
import admin.MAIN.Data_access_object.SalonDAO;
import admin.MAIN.Objects.Salon;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
public class SalonDaoJdbc implements SalonDAO {
    @Override
    public void insert(Connection conn, Salon s) throws Exception {
        String sql = "INSERT INTO SALONES (IDSALON, CAPACIDAD, TIPO) VALUES (?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, s.getIdSalon());
            ps.setInt(2, s.getCapacidad());
            ps.setString(3, s.getTipo());
            ps.executeUpdate();
        }
    }

    @Override
    public void update(Connection conn, Salon s) throws Exception {
        String sql =
                    "UPDATE SALONES SET CAPACIDAD = ?, TIPO = ? " +
                    "WHERE IDSALON = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, s.getCapacidad());
            ps.setString(2, s.getTipo());
            ps.setString(3, s.getIdSalon());
            ps.executeUpdate();
        }
    }

    @Override
    public void delete(Connection conn, String idSalon) throws Exception {
        String sql = "DELETE FROM SALONES WHERE IDSALON = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, idSalon);
            ps.executeUpdate();
        }
    }

    @Override
    public Optional<Salon> findById(Connection conn, String idSalon) throws Exception {
        String sql = "SELECT IDSALON, CAPACIDAD, TIPO FROM SALONES WHERE IDSALON = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, idSalon);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Salon s = new Salon(
                            rs.getString("IDSALON"),
                            rs.getInt("CAPACIDAD"),
                            rs.getString("TIPO")
                    );
                    return Optional.of(s);
                }
            }
        }
        return Optional.empty();
    }

    @Override
    public List<Salon> findAll(Connection conn) throws Exception {
        String sql = "SELECT IDSALON, CAPACIDAD, TIPO FROM SALONES";
        List<Salon> list = new ArrayList<>();
        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Salon s = new Salon(
                        rs.getString("IDSALON"),
                        rs.getInt("CAPACIDAD"),
                        rs.getString("TIPO")
                );
                list.add(s);
            }
        }
        return list;
    }

    @Override
    public List<Salon> findByCriteria(Connection conn, Integer capacidad, String tipo) throws Exception {
        StringBuilder sql = new StringBuilder(
                "SELECT IDSALON, CAPACIDAD, TIPO FROM SALONES WHERE 1=1 "
        );
        List<Object> params = new ArrayList<>();
        if (capacidad != null) {
            sql.append("AND CAPACIDAD >= ? ");
            params.add(capacidad);
        }
        if (tipo != null && !tipo.isBlank()) {
            sql.append("AND TIPO = ? ");
            params.add(tipo);
        }
        List<Salon> list = new ArrayList<>();
        try (PreparedStatement ps = conn.prepareStatement(sql.toString())) {
            for (int i = 0; i < params.size(); i++) {
                ps.setObject(i + 1, params.get(i));
            }
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Salon s = new Salon(
                        rs.getString("IDSALON"),
                        rs.getInt("CAPACIDAD"),
                        rs.getString("TIPO")
                );
                list.add(s);
            }
        }
        return list;
    }
}
