package admin.MAIN.JDBC_DAOS;
import admin.MAIN.Data_access_object.CursoDAO;
import admin.MAIN.Objects.Curso;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
public class CursoDaoJdbc implements CursoDAO {
    @Override
    public long insert(Connection conn, Curso c) throws Exception {
        String sql = 
                    "INSERT INTO CURSOS (CLAVE, SECCION, TITULO, PROFESOR, ALUMNOS) " +
                    "VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, c.getClave());
            ps.setInt(2, c.getSecc());
            ps.setString(3, c.getTitulo());
            ps.setString(4, c.getProf());
            ps.setInt(5, c.getAlumnos());
            ps.executeUpdate();
            return 1; 
        }
    }

    @Override
    public void update(Connection conn, Curso c) throws Exception {
        String sql =
                    "UPDATE CURSOS SET TITULO = ?, PROFESOR = ?, ALUMNOS = ? " +
                    "WHERE CLAVE = ? AND SECCION = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, c.getTitulo());
            ps.setString(2, c.getProf());
            ps.setInt(3, c.getAlumnos());
            ps.setString(4, c.getClave());
            ps.setInt(5, c.getSecc());
            ps.executeUpdate();
        }
    }

    @Override
    public void delete(Connection conn, String clave, int secc) throws Exception {
        String sql = "DELETE FROM CURSOS WHERE CLAVE = ? AND SECCION = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, clave);
            ps.setInt(2, secc);
            ps.executeUpdate();
        }
    }

    @Override
    public Optional<Curso> find(Connection conn, String clave, int secc) throws Exception {
        String sql =
                    "SELECT CLAVE, SECCION, TITULO, PROFESOR, ALUMNOS " +
                    "FROM CURSOS WHERE CLAVE = ? AND SECCION = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, clave);
            ps.setInt(2, secc);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Curso c = new Curso(
                            rs.getString("CLAVE"),
                            rs.getInt("SECCION"),
                            rs.getString("TITULO"),
                            rs.getString("PROFESOR"),
                            rs.getInt("ALUMNOS")
                    );
                    return Optional.of(c);
                }
            }
        }
        return Optional.empty();
    }

    @Override
    public List<Curso> findAll(Connection conn) throws Exception {
        String sql = "SELECT CLAVE, SECCION, TITULO, PROFESOR, ALUMNOS FROM CURSOS";
        List<Curso> list = new ArrayList<>();
        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Curso c = new Curso(
                        rs.getString("CLAVE"),
                        rs.getInt("SECCION"),
                        rs.getString("TITULO"),
                        rs.getString("PROFESOR"),
                        rs.getInt("ALUMNOS")
                );
                list.add(c);
            }
        }
        return list;
    }

    @Override
    public List<Curso> findByProfesor(Connection conn, String profesor) throws Exception {
        String sql =
                    "SELECT CLAVE, SECCION, TITULO, PROFESOR, ALUMNOS " +
                    "FROM CURSOS WHERE PROFESOR = ?";
        List<Curso> list = new ArrayList<>();
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, profesor);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Curso c = new Curso(
                            rs.getString("CLAVE"),
                            rs.getInt("SECCION"),
                            rs.getString("TITULO"),
                            rs.getString("PROFESOR"),
                            rs.getInt("ALUMNOS")
                    );
                    list.add(c);
                }
            }
        }
        return list;
    }
}
