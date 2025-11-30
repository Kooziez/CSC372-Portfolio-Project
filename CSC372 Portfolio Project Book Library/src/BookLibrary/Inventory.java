package BookLibrary;

import java.util.ArrayList;

public class Inventory {

    private ArrayList<Book> mainInventory;
    private ArrayList<Book> borrowedBooks;

    public Inventory() {
        mainInventory = new ArrayList<>();
        borrowedBooks = new ArrayList<>();
    }

    // Add a book to the main inventory
    public void addBook(Book book) {
        mainInventory.add(book);
    }

    // Borrow book by ID
    public boolean borrowBook(int id) {
        for (Book b : mainInventory) {
            if (b.getId() == id) {
                borrowedBooks.add(b);
                mainInventory.remove(b);
                return true;
            }
        }
        return false;
    }

    // Return book by ID
    public boolean returnBook(int id) {
        for (Book b : borrowedBooks) {
            if (b.getId() == id) {
                mainInventory.add(b);
                borrowedBooks.remove(b);
                return true;
            }
        }
        return false;
    }

    // Print all books in main inventory
    public void printAll() {
        if (mainInventory.isEmpty()) {
            System.out.println("No books available in the library.");
            return;
        }

        for (Book b : mainInventory) {
            b.printBookInfo();
        }
    }

    // Search by title
    public ArrayList<Book> searchByTitle(String title) {
        ArrayList<Book> results = new ArrayList<>();

        for (Book b : mainInventory) {
            if (b.getTitle().toLowerCase().contains(title.toLowerCase())) {
                results.add(b);
            }
        }
        return results;
    }


    // Find Book by ID
    // =============================
    public Book findBookById(int id) {
        for (Book b : mainInventory) {
            if (b.getId() == id) {
                return b;
            }
        }
        return null;
    }


    // Edit Book Info
    // =============================
    public boolean editBookInfo(int id, String newTitle, String newAuthor, String newIsbn, int newPages) {
        Book book = findBookById(id);

        if (book == null) {
            return false;
        }

        book.setTitle(newTitle);
        book.setAuthor(newAuthor);
        book.setIsbn(newIsbn);
        book.setPages(newPages);

        return true;
    }

    public int getMainInventoryCount() {
        return mainInventory.size();
    }
}
