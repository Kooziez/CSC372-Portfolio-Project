package BookLibrary;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class LibraryGUI extends JFrame {

    private Inventory inventory;

    public LibraryGUI() {
        inventory = new Inventory();

        setTitle("Library System");
        setSize(500, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Create panel for buttons
        // ==========================
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(7, 1, 10, 10)); // 7 rows, 10px spacing
        buttonPanel.setBackground(new Color(30, 30, 30)); // dark grey background
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50)); // padding
        
        JLabel titleLabel = new JLabel("Library Management System", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24)); // font
        titleLabel.setForeground(new Color(255, 255, 255)); // white text
        titleLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0)); // padding top & bottom
        titleLabel.setBackground(new Color(30, 30, 30)); //dark grey background
        titleLabel.setOpaque(true);
        add(titleLabel, BorderLayout.NORTH); // place it at the top

        // Buttons with colors
        // ==========================
        JButton addBookBtn = createButton("Add Book", new Color(102, 205, 170));
        JButton borrowBookBtn = createButton("Borrow Book", new Color(255, 165, 0));
        JButton returnBookBtn = createButton("Return Book", new Color(255, 215, 0));
        JButton searchBtn = createButton("Search by Title", new Color(100, 149, 237));
        JButton printAllBtn = createButton("Print All Books", new Color(123, 104, 238)); 
        JButton editBookBtn = createButton("Edit Book Info", new Color(147, 112, 219));
        JButton exitBtn = createButton("Exit", new Color(220, 20, 60));

        
        // Add buttons to panel
        // ==========================
        buttonPanel.add(addBookBtn);
        buttonPanel.add(borrowBookBtn);
        buttonPanel.add(returnBookBtn);
        buttonPanel.add(searchBtn);
        buttonPanel.add(printAllBtn);
        buttonPanel.add(editBookBtn);
        buttonPanel.add(exitBtn);

        add(buttonPanel, BorderLayout.CENTER);

        // Button actions
        // ==========================
        addBookBtn.addActionListener(e -> addBookGUI());
        borrowBookBtn.addActionListener(e -> borrowBookGUI());
        returnBookBtn.addActionListener(e -> returnBookGUI());
        searchBtn.addActionListener(e -> searchBookGUI());
        printAllBtn.addActionListener(e -> printAllBooksGUI());
        editBookBtn.addActionListener(e -> editBookGUI());
        exitBtn.addActionListener(e -> System.exit(0));

        setVisible(true);
    }

    // Helper to create colorful buttons
    // ==========================
    private JButton createButton(String text, Color color) {
        JButton btn = new JButton(text);
        btn.setBackground(color);
        btn.setForeground(Color.BLACK);
        btn.setFont(new Font("Arial", Font.BOLD, 16));
        btn.setOpaque(true);
        btn.setBorderPainted(false);
        return btn;
    }

    // ADD BOOK
    // ==========================
    private void addBookGUI() {
        while (true) {
            JTextField idField = new JTextField();
            JTextField titleField = new JTextField();
            JTextField authorField = new JTextField();
            JTextField isbnField = new JTextField();
            JTextField pagesField = new JTextField();

            Object[] message = {
                    "ID:", idField,
                    "Title:", titleField,
                    "Author:", authorField,
                    "ISBN:", isbnField,
                    "Pages:", pagesField
            };

            int option = JOptionPane.showConfirmDialog(null, message, "Add New Book", JOptionPane.OK_CANCEL_OPTION);
            if (option != JOptionPane.OK_OPTION) return; // allow cancel/close

            try {
                int id = Integer.parseInt(idField.getText().trim());
                int pages = Integer.parseInt(pagesField.getText().trim());
                String title = titleField.getText().trim();
                String author = authorField.getText().trim();
                String isbn = isbnField.getText().trim();

                if (title.isEmpty() || author.isEmpty() || isbn.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "All fields are required.");
                    continue;
                }

                Book newBook = new Book(id, title, author, isbn, pages);
                inventory.addBook(newBook);
                JOptionPane.showMessageDialog(null, "Book added successfully!");
                break;

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "ID and Pages must be valid numbers.");
            }
        }
    }

    // BORROW BOOK
    // ==========================
    private void borrowBookGUI() {
        while (true) {
            String input = JOptionPane.showInputDialog("Enter Book ID to borrow:");
            if (input == null) return;
            input = input.trim();
            if (input.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Book ID is required.");
                continue;
            }

            try {
                int id = Integer.parseInt(input);
                boolean success = inventory.borrowBook(id);
                JOptionPane.showMessageDialog(null,
                        success ? "Book borrowed successfully!" : "Book not found or unavailable.");
                break;
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Invalid ID. Enter a number.");
            }
        }
    }

    // RETURN BOOK
    // ==========================
    private void returnBookGUI() {
        while (true) {
            String input = JOptionPane.showInputDialog("Enter Book ID to return:");
            if (input == null) return;
            input = input.trim();
            if (input.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Book ID is required.");
                continue;
            }

            try {
                int id = Integer.parseInt(input);
                boolean success = inventory.returnBook(id);
                JOptionPane.showMessageDialog(null,
                        success ? "Book returned successfully!" : "Book not currently borrowed.");
                break;
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Invalid ID. Enter a number.");
            }
        }
    }
    
    // Search by Title
    // ==========================
    private void searchBookGUI() {
        while (true) {
            String title = JOptionPane.showInputDialog("Enter title or partial title to search:");
            if (title == null) return;
            title = title.trim();
            if (title.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Title is required.");
                continue;
            }

            ArrayList<Book> results = inventory.searchByTitle(title);
            if (results.isEmpty()) {
                JOptionPane.showMessageDialog(null, "No matching books found.");
            } else {
                StringBuilder sb = new StringBuilder("Results:\n");
                for (Book b : results) {
                    sb.append(b.getTitle()).append(" (ID: ").append(b.getId()).append(")\n");
                }
                JOptionPane.showMessageDialog(null, sb.toString());
            }
            break;
        }
    }

    // Print all Books
    // ==========================
    private void printAllBooksGUI() {
        ArrayList<Book> books = inventory.searchByTitle(""); // get all books
        if (books.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No books in library.");
        } else {
            StringBuilder sb = new StringBuilder("All Books:\n");
            for (Book b : books) {
                sb.append(b.getTitle()).append(" (ID: ").append(b.getId()).append(")\n");
            }
            JOptionPane.showMessageDialog(null, sb.toString());
        }
    }

    // Edit Book Info
    // ==========================
    private void editBookGUI() {
        while (true) {
            String input = JOptionPane.showInputDialog("Enter Book ID to edit:");
            if (input == null) return;
            input = input.trim();
            if (input.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Book ID is required.");
                continue;
            }

            try {
                int id = Integer.parseInt(input);
                Book b = inventory.findBookById(id);
                if (b == null) {
                    JOptionPane.showMessageDialog(null, "Book not found.");
                    return;
                }

                JTextField titleField = new JTextField(b.getTitle());
                JTextField authorField = new JTextField(b.getAuthor());
                JTextField isbnField = new JTextField(b.getIsbn());
                JTextField pagesField = new JTextField(String.valueOf(b.getPages()));

                Object[] message = {
                        "Title:", titleField,
                        "Author:", authorField,
                        "ISBN:", isbnField,
                        "Pages:", pagesField
                };

                while (true) {
                    int option = JOptionPane.showConfirmDialog(null, message, "Edit Book", JOptionPane.OK_CANCEL_OPTION);
                    if (option != JOptionPane.OK_OPTION) return;

                    String title = titleField.getText().trim();
                    String author = authorField.getText().trim();
                    String isbn = isbnField.getText().trim();
                    String pagesStr = pagesField.getText().trim();

                    if (title.isEmpty() || author.isEmpty() || isbn.isEmpty() || pagesStr.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "All fields are required.");
                        continue;
                    }

                    try {
                        int pages = Integer.parseInt(pagesStr);
                        b.setTitle(title);
                        b.setAuthor(author);
                        b.setIsbn(isbn);
                        b.setPages(pages);
                        JOptionPane.showMessageDialog(null, "Book updated successfully!");
                        break;
                    } catch (NumberFormatException ex) {
                        JOptionPane.showMessageDialog(null, "Pages must be a number.");
                    }
                }
                break;

            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Invalid ID. Enter a number.");
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(LibraryGUI::new);
    }
}
