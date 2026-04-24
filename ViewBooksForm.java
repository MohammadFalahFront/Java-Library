import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class ViewBooksForm extends JFrame {
    private JTable booksTable;

    public ViewBooksForm() {
        setTitle("View All Books");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        // Table columns
        String[] columnNames = {"Title", "Author", "ISBN", "Available"};
        DefaultTableModel tableModel = new DefaultTableModel(columnNames, 0);
        booksTable = new JTable(tableModel);
        loadBooks(tableModel);

        JScrollPane scrollPane = new JScrollPane(booksTable);
        add(scrollPane, BorderLayout.CENTER);
    }

    private void loadBooks(DefaultTableModel model) {
        String sql = "SELECT title, author, isbn, available FROM books";

        try (Connection conn = Database.connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                String title = rs.getString("title");
                String author = rs.getString("author");
                String isbn = rs.getString("isbn");
                boolean available = rs.getBoolean("available");
                model.addRow(new Object[]{title, author, isbn, available});
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error loading books: " + e.getMessage());
        }
    }
}
