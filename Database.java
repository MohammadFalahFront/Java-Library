import java.sql.*;

public class Database {
    public static Connection connect() {
        Connection conn = null;
        try {
            String url = "jdbc:sqlite:library_MohammadFalah.db";
            conn = DriverManager.getConnection(url);
            System.out.println("Database connected successfully.");
        } catch (SQLException e) {
            System.out.println("Erorr in connected" + e.getMessage());
        }
        return conn;
    }

    public static void createTable() {
        String sql = """
            CREATE TABLE IF NOT EXISTS books (
                book_id INTEGER PRIMARY KEY AUTOINCREMENT,
                title TEXT,
                author TEXT,
                isbn TEXT UNIQUE,
                available BOOLEAN
            );
        """;

        try (Connection conn = connect()) {
            if (conn == null) {
                System.out.println("No connection to the database table.");
                return;
            }
            Statement stmt = conn.createStatement();
            stmt.execute(sql);
            System.out.println("Database table created successfully.");
        } catch (SQLException e) {
            System.out.println("Erorr in create table" + e.getMessage());
        }
    }
}
