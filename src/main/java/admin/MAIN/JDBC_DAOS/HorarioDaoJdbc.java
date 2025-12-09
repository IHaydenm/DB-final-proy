package admin.MAIN.JDBC_DAOS;
import admin.MAIN.Data_access_object.HorarioDAO;
import admin.MAIN.Objects.Horario;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
public class HorarioDaoJdbc implements HorarioDAO {
    @Override
    public long insert(Connection conn, Horario h) throws Exception {
        String sql =
                    "INSERT INTO HORARIO " +
                    "(IDHORARIO, CLAVE, SECCION, DIASEM, HORA, MINUTO, DURACION, PERIODO, SEMESTRE, IDSALON) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        String identitySql = "SELECT SCOPE_IDENTITY()";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, h.getId());
            ps.setString(2, h.getClave());
            ps.setInt(3, h.getSecc());
            ps.setInt(4, h.getDiaSem());
            ps.setInt(5, h.getHora());
            ps.setInt(6, h.getMinuto());
            ps.setInt(7, h.getDuracion());
            ps.setString(8, h.getPeriodo());
            ps.setInt(9, h.getSemestre());
            ps.setString(10, h.getIdSalon());
            ps.executeUpdate();
        }
        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(identitySql)) {
            if (rs.next()) {
                long idGenerado = rs.getLong(1);
                h.setId(idGenerado);
                return idGenerado;
            } else {
                throw new SQLException("No se pudo obtener el ID generado de HORARIO");
            }
        }
    }
    @Override
    public void update(Connection conn, Horario h) throws Exception {
        String sql = """
                    UPDATE HORARIO
                    SET CLAVE=?, SECCION=?, DIASEM=?, HORA=?, MINUTO=?, DURACION=?, PERIODO=?, SEMESTRE=?, IDSALON=?
                    WHERE IDHORARIO = ?
                    """;
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, h.getClave());
            ps.setInt(2, h.getSecc());
            ps.setInt(3, h.getDiaSem());
            ps.setInt(4, h.getHora());
            ps.setInt(5, h.getMinuto());
            ps.setInt(6, h.getDuracion());
            ps.setString(7, h.getPeriodo());
            ps.setInt(8, h.getSemestre());
            ps.setString(9, h.getIdSalon());
            ps.setLong(10, h.getId());
            ps.executeUpdate();
        }
    }
    @Override
    public void delete(Connection conn, long idHorario) throws Exception {
        String sql = "DELETE FROM HORARIO WHERE IDHORARIO = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, idHorario);
            ps.executeUpdate();
        }
    }

    @Override
    public Optional<Horario> findById(Connection conn, long idHorario) throws Exception {
        String sql = """
                    SELECT IDHORARIO, CLAVE, SECCION, DIASEM, HORA, MINUTO, DURACION, PERIODO, SEMESTRE, IDSALON
                    FROM HORARIO
                    WHERE IDHORARIO = ?
                    """;
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, idHorario);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Horario h = new Horario(
                            rs.getLong("IDHORARIO"),
                            rs.getString("CLAVE"),
                            rs.getInt("SECCION"),
                            rs.getInt("DIASEM"),
                            rs.getInt("HORA"),
                            rs.getInt("MINUTO"),
                            rs.getInt("DURACION"),
                            rs.getString("PERIODO"),
                            rs.getInt("SEMESTRE"),
                            rs.getString("IDSALON")
                    );
                    return Optional.of(h);
                }
            }
        }
        return Optional.empty();
    }

    @Override
    public List<Horario> findByCurso(Connection conn, String clave, int secc) throws Exception {
        String sql = """
                    SELECT IDHORARIO, CLAVE, SECCION, DIASEM, HORA, MINUTO, DURACION, PERIODO, SEMESTRE, IDSALON
                    FROM HORARIO
                    WHERE CLAVE = ? AND SECCION = ?
                    ORDER BY DIASEM, HORA, MINUTO
                    """;
        List<Horario> lista = new ArrayList<>();
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, clave);
            ps.setInt(2, secc);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Horario h = new Horario(
                            rs.getLong("IDHORARIO"),
                            rs.getString("CLAVE"),
                            rs.getInt("SECCION"),
                            rs.getInt("DIASEM"),
                            rs.getInt("HORA"),
                            rs.getInt("MINUTO"),
                            rs.getInt("DURACION"),
                            rs.getString("PERIODO"),
                            rs.getInt("SEMESTRE"),
                            rs.getString("IDSALON")
                    );
                    lista.add(h);
                }
            }
        }
        return lista;
    }

    @Override
    public List<Horario> findBySalon(Connection conn, String idSalon) throws Exception {
        String sql = """
                    SELECT IDHORARIO, CLAVE, SECCION, DIASEM, HORA, MINUTO, DURACION, PERIODO, SEMESTRE, IDSALON
                    FROM HORARIO
                    WHERE IDSALON = ?
                    ORDER BY DIASEM, HORA, MINUTO
                    """;
        List<Horario> lista = new ArrayList<>();
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, idSalon);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Horario h = new Horario(
                            rs.getLong("IDHORARIO"),
                            rs.getString("CLAVE"),
                            rs.getInt("SECCION"),
                            rs.getInt("DIASEM"),
                            rs.getInt("HORA"),
                            rs.getInt("MINUTO"),
                            rs.getInt("DURACION"),
                            rs.getString("PERIODO"),
                            rs.getInt("SEMESTRE"),
                            rs.getString("IDSALON")
                    );
                    lista.add(h);
                }
            }
        }
        return lista;
    }
    @Override
    public List<Horario> findAll(Connection conn) throws Exception {
        String sql = """
                    SELECT IDHORARIO, CLAVE, SECCION, DIASEM, HORA, MINUTO, DURACION, PERIODO, SEMESTRE, IDSALON
                    FROM HORARIO
                    ORDER BY CLAVE, SECCION, DIASEM, HORA, MINUTO
                    """;
        List<Horario> lista = new ArrayList<>();
        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Horario h = new Horario(
                        rs.getLong("IDHORARIO"),
                        rs.getString("CLAVE"),
                        rs.getInt("SECCION"),
                        rs.getInt("DIASEM"),
                        rs.getInt("HORA"),
                        rs.getInt("MINUTO"),
                        rs.getInt("DURACION"),
                        rs.getString("PERIODO"),
                        rs.getInt("SEMESTRE"),
                        rs.getString("IDSALON")
                );
                lista.add(h);
            }
        }
        return lista;
    }
}
