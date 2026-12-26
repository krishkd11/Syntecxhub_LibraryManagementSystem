
import java.util.ArrayList;
import java.util.Scanner;
import java.io.*;
import java.nio.file.*;

public class LibraryManagementSystem {

    static Scanner sc = new Scanner(System.in);

    static ArrayList<Book> books = new ArrayList<>();

    static final String FILE_NAME = "books.txt";

    // Book details
    static class Book {
        String id;
        String name;
        String author;

        Book(String id, String name, String author) {
            this.id = id;
            this.name = name;
            this.author = author;
        }
    }

    // Main method
    public static void main(String[] args) {

        loadBooks();

        while (true) {

            System.out.println("\n===== LIBRARY MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Book");
            System.out.println("2. Remove Book");
            System.out.println("3. Search Book");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");

            String choice = sc.nextLine();

            switch (choice) {

                case "1":
                    addBook();
                    break;

                case "2":
                    removeBook();
                    break;

                case "3":
                    searchBook();
                    break;

                case "4":
                    System.out.println("Thank you!");
                    return;

                default:
                    System.out.println("Invalid choice! Please enter 1 to 4.");
            }
        }
    }

    // Add Book Function
    static void addBook() {

        System.out.print("Enter Book ID: ");
        String id = sc.nextLine().trim();

        if (id.isEmpty() || id.contains("|")) {
            System.out.println("Invalid Book ID!");
            return;
        }

        for (Book book : books) {
            if (book.id.equalsIgnoreCase(id)) {
                System.out.println("Book ID already exists!");
                return;
            }
        }

        System.out.print("Enter Book Name: ");
        String name = sc.nextLine().trim();

        if (name.isEmpty() || name.contains("|")) {
            System.out.println("Invalid Book Name!");
            return;
        }

        System.out.print("Enter Author Name: ");
        String author = sc.nextLine().trim();

        if (author.isEmpty() || author.contains("|")) {
            System.out.println("Invalid Author Name!");
            return;
        }

        Book newBook = new Book(id, name, author);

        books.add(newBook);

        saveBooks();

        System.out.println("Book added successfully!");
    }

    // Remove Book Function
    static void removeBook() {

        System.out.print("Enter Book ID to remove: ");
        String id = sc.nextLine().trim();

        for (Book book : books) {

            if (book.id.equalsIgnoreCase(id)) {

                books.remove(book);

                saveBooks();

                System.out.println("Book removed successfully!");
                return;
            }
        }

        System.out.println("Book not found!");
    }

    // Search Book Function
    static void searchBook() {

        System.out.print("Enter Book ID or Book Name: ");
        String search = sc.nextLine().trim();

        if (search.isEmpty()) {
            System.out.println("Please enter a search value!");
            return;
        }

        boolean found = false;

        for (Book book : books) {

            if (book.id.equalsIgnoreCase(search) ||
                book.name.toLowerCase().contains(search.toLowerCase())) {

                System.out.println("\nBook Found!");
                System.out.println("Book ID: " + book.id);
                System.out.println("Book Name: " + book.name);
                System.out.println("Author: " + book.author);

                found = true;
            }
        }

        if (!found) {
            System.out.println("Book not found!");
        }
    }

    // Save Books to File
    static void saveBooks() {

        try (BufferedWriter writer =
                new BufferedWriter(new FileWriter(FILE_NAME))) {

            for (Book book : books) {

                writer.write(book.id + "|" +
                             book.name + "|" +
                             book.author);

                writer.newLine();
            }

        } catch (IOException e) {

            System.out.println("Error saving books: " + e.getMessage());
        }
    }

    // Load Books from File
    static void loadBooks() {

        try {

            Path path = Paths.get(FILE_NAME);

            if (!Files.exists(path)) {
                return;
            }

            for (String line : Files.readAllLines(path)) {

                String[] details = line.split("\\|", -1);

                if (details.length == 3 &&
                    !details[0].isEmpty() &&
                    !details[1].isEmpty() &&
                    !details[2].isEmpty()) {

                    books.add(new Book(
                        details[0],
                        details[1],
                        details[2]
                    ));
                }
            }

        } catch (IOException e) {

            System.out.println("Error loading books: " + e.getMessage());
        }
    }
}
