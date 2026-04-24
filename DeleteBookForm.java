import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class DeleteBookForm extends JFrame {
    private JTextField searchField;
    private JButton deleteButton;

    public DeleteBookForm() {
        setTitle("Delete Book");
        setSize(400, 200);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JLabel searchLabel = new JLabel("Enter Title or ISBN:");
        searchField = new JTextField(20);
        deleteButton = new JButton("Delete Book");

        JPanel panel = new JPanel(new GridLayout(3, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        panel.add(searchLabel);
        panel.add(searchField);
        panel.add(deleteButton);

        add(panel);

        deleteButton.addActionListener(e -> deleteBook());
    }

    private void deleteBook() {
        String search = searchField.getText();
        String sql = "DELETE FROM books WHERE title = ? OR isbn = ?";

        try (Connection conn = Database.connect();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, search);
            stmt.setString(2, search);

            int rows = stmt.executeUpdate();
            if (rows > 0) {
                JOptionPane.showMessageDialog(this, "Book deleted successfully.");
                searchField.setText("");
            } else {
                JOptionPane.showMessageDialog(this, "Book not found.");
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error deleting book: " + e.getMessage());
        }
    }
}
