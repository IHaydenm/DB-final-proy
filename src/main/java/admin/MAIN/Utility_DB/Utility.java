package admin.MAIN.Utility_DB;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Utility {
    private static final String URL = "jdbc:sqlserver://localhost:1433;" + "databaseName=ReservacionesDB;" + "encrypt=false;" + "integratedSecurity=true;";

    static {
        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("Hubo un error al cargar el JDBC", e);
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL);
    }
}
