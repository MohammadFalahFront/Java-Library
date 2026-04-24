import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class AddBookForm extends JFrame {
    private JTextField titleField, authorField, isbnField;
    private JCheckBox availableCheckBox;
    private JButton addButton;

    public AddBookForm() {
        setTitle("Add Book");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Create components
        JLabel titleLabel = new JLabel("Title:");
        titleField = new JTextField(20);

        JLabel authorLabel = new JLabel("Author:");
        authorField = new JTextField(20);

        JLabel isbnLabel = new JLabel("ISBN:");
        isbnField = new JTextField(20);

        availableCheckBox = new JCheckBox("Available");

        addButton = new JButton("Add Book");

        // Layout
        JPanel panel = new JPanel(new GridLayout(5, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        panel.add(titleLabel);
        panel.add(titleField);
        panel.add(authorLabel);
        panel.add(authorField);
        panel.add(isbnLabel);
        panel.add(isbnField);
        panel.add(new JLabel("")); // empty label for spacing
        panel.add(availableCheckBox);
        panel.add(new JLabel("")); // empty label
        panel.add(addButton);

        add(panel);

        // Action
        addButton.addActionListener(e -> addBook());
    }

    private void addBook() {
        String title = titleField.getText();
        String author = authorField.getText();
        String isbn = isbnField.getText();
        boolean available = availableCheckBox.isSelected();

        String sql = "INSERT INTO books(title, author, isbn, available) VALUES(?, ?, ?, ?)";

        try (Connection conn = Database.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, title);
            pstmt.setString(2, author);
            pstmt.setString(3, isbn);
            pstmt.setBoolean(4, available);
            pstmt.executeUpdate();
            JOptionPane.showMessageDialog(this, "Book added successfully!");
            clearForm();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    private void clearForm() {
        titleField.setText("");
        authorField.setText("");
        isbnField.setText("");
        availableCheckBox.setSelected(false);
    }
}
