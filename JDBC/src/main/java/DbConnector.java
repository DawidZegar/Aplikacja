import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DbConnector {

    private static final String URL = "jdbc:sqlite:serwis.db";

    public static Connection connect() throws SQLException {

        Connection conn = DriverManager.getConnection(URL);

        Statement stmt = conn.createStatement();

        stmt.execute("""
                CREATE TABLE IF NOT EXISTS zgloszenia (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    sprzet TEXT NOT NULL,
                    koszt_naprawy REAL NOT NULL
                )
                """);

        return conn;
    }
}