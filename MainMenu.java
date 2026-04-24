import javax.swing.*;
import java.awt.*;

public class MainMenu extends JFrame {

    public MainMenu() {
        setTitle("Library Management System");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JButton addButton = new JButton("Add Book");
        JButton editButton = new JButton("Edit Book");
        JButton deleteButton = new JButton("Delete Book");
        JButton viewButton = new JButton("View Books");

        // Layout
        JPanel panel = new JPanel(new GridLayout(4, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
        panel.add(addButton);
        panel.add(editButton);
        panel.add(deleteButton);
        panel.add(viewButton);

        add(panel);

        // Actions
        addButton.addActionListener(e -> new AddBookForm().setVisible(true));
        editButton.addActionListener(e -> new EditBookForm().setVisible(true));
        deleteButton.addActionListener(e -> new DeleteBookForm().setVisible(true));
        viewButton.addActionListener(e -> new ViewBooksForm().setVisible(true));
    }
}
