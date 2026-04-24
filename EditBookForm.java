import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class EditBookForm extends JFrame {
    private JTextField searchField, titleField, authorField, isbnField;
    private JCheckBox availableCheckBox;
    private JButton searchButton, updateButton;

    public EditBookForm() {
        setTitle("Edit Book");
        setSize(400, 350);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        // Search
        JLabel searchLabel = new JLabel("Search by Title or ISBN:");
        searchField = new JTextField(20);
        searchButton = new JButton("Search");

        // Book fields
        JLabel titleLabel = new JLabel("Title:");
        titleField = new JTextField(20);

        JLabel authorLabel = new JLabel("Author:");
        authorField = new JTextField(20);

        JLabel isbnLabel = new JLabel("ISBN:");
        isbnField = new JTextField(20);

        availableCheckBox = new JCheckBox("Available");
        updateButton = new JButton("Update Book");

        // Layout
        JPanel panel = new JPanel(new GridLayout(7, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        panel.add(searchLabel);
        panel.add(searchField);
        panel.add(new JLabel(""));
        panel.add(searchButton);
        panel.add(titleLabel);
        panel.add(titleField);
        panel.add(authorLabel);
        panel.add(authorField);
        panel.add(isbnLabel);
        panel.add(isbnField);
        panel.add(new JLabel(""));
        panel.add(availableCheckBox);
        panel.add(new JLabel(""));
        panel.add(updateButton);

        add(panel);

        // Actions
        searchButton.addActionListener(e -> searchBook());
        updateButton.addActionListener(e -> updateBook());
    }

    private void searchBook() {
        String search = searchField.getText();
        String sql = "SELECT * FROM books WHERE title = ? OR isbn = ?";

        try (Connection conn = Database.connect();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, search);
            stmt.setString(2, search);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                titleField.setText(rs.getString("title"));
                authorField.setText(rs.getString("author"));
                isbnField.setText(rs.getString("isbn"));
                availableCheckBox.setSelected(rs.getBoolean("available"));
            } else {
                JOptionPane.showMessageDialog(this, "Book not found.");
                clearFields();
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error searching book: " + e.getMessage());
        }
    }

    private void updateBook() {
        String newTitle = titleField.getText();
        String newAuthor = authorField.getText();
        String newISBN = isbnField.getText();
        boolean available = availableCheckBox.isSelected();
        String search = searchField.getText();

        String sql = "UPDATE books SET title = ?, author = ?, isbn = ?, available = ? WHERE title = ? OR isbn = ?";

        try (Connection conn = Database.connect();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, newTitle);
            stmt.setString(2, newAuthor);
            stmt.setString(3, newISBN);
            stmt.setBoolean(4, available);
            stmt.setString(5, search);
            stmt.setString(6, search);

            int rows = stmt.executeUpdate();
            if (rows > 0) {
                JOptionPane.showMessageDialog(this, "Book updated successfully.");
                clearFields();
            } else {
                JOptionPane.showMessageDialog(this, "No matching book to update.");
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error updating book: " + e.getMessage());
        }
    }

    private void clearFields() {
        titleField.setText("");
        authorField.setText("");
        isbnField.setText("");
        availableCheckBox.setSelected(false);
    }
}
