package BookLibrary;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Inventory inventory = new Inventory();

        while (true) {
            System.out.println("\n===== Library Menu =====");
            System.out.println("1. Add Book");
            System.out.println("2. Borrow Book");
            System.out.println("3. Return Book");
            System.out.println("4. Search by Title");
            System.out.println("5. Print All Books");
            System.out.println("6. Edit Book Info");
            System.out.println("7. Exit");
            System.out.print("Choose an option: ");

            int choice = 0;
            try {
                choice = scanner.nextInt();
                scanner.nextLine();
            } catch (InputMismatchException e) {
                System.out.println("Invalid option. Please enter a number 1–7.");
                scanner.nextLine();
                continue;
            }

            switch (choice) {

                // 1. Add Book
                //================================
                case 1:
                    int id = -1, pages = -1;
                    String title = "", author = "", isbn = "";

                    // ID
                    while (true) {
                        System.out.print("Enter Book ID: ");
                        try {
                            id = scanner.nextInt();
                            scanner.nextLine();
                            break;
                        } catch (InputMismatchException e) {
                            System.out.println("Invalid ID. Enter a number.");
                            scanner.nextLine();
                        }
                    }

                    // Title
                    while (true) {
                        System.out.print("Enter Title: ");
                        title = scanner.nextLine();
                        if (!title.trim().isEmpty()) break;
                        System.out.println("Title cannot be empty.");
                    }

                    // Author
                    while (true) {
                        System.out.print("Enter Author: ");
                        author = scanner.nextLine();
                        if (!author.trim().isEmpty()) break;
                        System.out.println("Author cannot be empty.");
                    }

                    // ISBN
                    while (true) {
                        System.out.print("Enter ISBN: ");
                        isbn = scanner.nextLine();
                        if (!isbn.trim().isEmpty()) break;
                        System.out.println("ISBN cannot be empty.");
                    }

                    // Pages
                    while (true) {
                        System.out.print("Enter Number of Pages: ");
                        try {
                            pages = scanner.nextInt();
                            scanner.nextLine();
                            if (pages > 0) break;
                            System.out.println("Pages must be a positive number.");
                        } catch (InputMismatchException e) {
                            System.out.println("Invalid number.");
                            scanner.nextLine();
                        }
                    }

                    inventory.addBook(new Book(id, title, author, isbn, pages));
                    System.out.println("Book added successfully!");
                    break;

                // 2. Borrow Book
                // =============================
                case 2:
                    int borrowId = -1;
                    while (true) {
                        System.out.print("Enter Book ID to borrow: ");
                        try {
                            borrowId = scanner.nextInt();
                            scanner.nextLine();
                            break;
                        } catch (InputMismatchException e) {
                            System.out.println("Invalid input. Enter a number.");
                            scanner.nextLine();
                        }
                    }

                    boolean borrowed = inventory.borrowBook(borrowId);
                    if (borrowed) System.out.println("Book successfully borrowed.");
                    else System.out.println("Book not found or already borrowed.");

                    break;

                // 3. Return Book
                // ==================================
                case 3:
                    int returnId = -1;
                    while (true) {
                        System.out.print("Enter Book ID to return: ");
                        try {
                            returnId = scanner.nextInt();
                            scanner.nextLine();
                            break;
                        } catch (InputMismatchException e) {
                            System.out.println("Invalid input. Enter a number.");
                            scanner.nextLine();
                        }
                    }

                    boolean returned = inventory.returnBook(returnId);
                    if (returned) System.out.println("Book successfully returned.");
                    else System.out.println("This book is not currently borrowed.");

                    break;

                // 4. Search by Title
                // ===========================
                case 4:
                    String searchTitle = "";
                    while (true) {
                        System.out.print("Enter title or part of title: ");
                        searchTitle = scanner.nextLine();
                        if (!searchTitle.trim().isEmpty()) break;
                        System.out.println("Title cannot be empty.");
                    }

                    var results = inventory.searchByTitle(searchTitle);
                    if (results.isEmpty()) {
                        System.out.println("No matching books found.");
                    } else {
                        System.out.println("Search Results:");
                        for (Book b : results) {
                            b.printBookInfo();
                        }
                    }
                    break;

                // 5. Print All Books
                // ====================
                case 5:
                    inventory.printAll();
                    break;


                // 6. Edit Book Info
                // ========================
                case 6:
                    int editId = -1;

                    while (true) {
                        System.out.print("Enter Book ID to edit: ");
                        try {
                            editId = scanner.nextInt();
                            scanner.nextLine();
                            break;
                        } catch (InputMismatchException e) {
                            System.out.println("Invalid ID. Enter a valid number.");
                            scanner.nextLine();
                        }
                    }

                    Book bookToEdit = inventory.findBookById(editId);
                    if (bookToEdit == null) {
                        System.out.println("Book not found.");
                        break;
                    }

                    System.out.println("Leave field blank to keep existing value.");

                    System.out.print("New Title (" + bookToEdit.getTitle() + "): ");
                    String newTitle = scanner.nextLine();
                    if (!newTitle.trim().isEmpty()) bookToEdit.setTitle(newTitle);

                    System.out.print("New Author (" + bookToEdit.getAuthor() + "): ");
                    String newAuthor = scanner.nextLine();
                    if (!newAuthor.trim().isEmpty()) bookToEdit.setAuthor(newAuthor);

                    System.out.print("New ISBN (" + bookToEdit.getIsbn() + "): ");
                    String newIsbn = scanner.nextLine();
                    if (!newIsbn.trim().isEmpty()) bookToEdit.setIsbn(newIsbn);

                    // Pages
                    System.out.print("New Pages (" + bookToEdit.getPages() + "): ");
                    String pagesInput = scanner.nextLine();
                    if (!pagesInput.trim().isEmpty()) {
                        try {
                            int newPages = Integer.parseInt(pagesInput);
                            if (newPages > 0) bookToEdit.setPages(newPages);
                            else System.out.println("Invalid number — pages unchanged.");
                        } catch (NumberFormatException e) {
                            System.out.println("Invalid number — pages unchanged.");
                        }
                    }

                    System.out.println("Book info updated.");
                    break;

                // 7. Exit
                // ========================
                case 7:
                    System.out.println("Exiting program. Goodbye!");
                    scanner.close();
                    return;

                default:
                    System.out.println("Invalid option. Please select between 1 and 7.");
            }
        }
    }
}

