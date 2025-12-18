package com.syntecxhub.library_management_system.cli;

import com.syntecxhub.library_management_system.domain.Book;
import com.syntecxhub.library_management_system.dto.BookRequest;
import com.syntecxhub.library_management_system.exception.BookNotFoundException;
import com.syntecxhub.library_management_system.exception.DuplicateIsbnException;
import com.syntecxhub.library_management_system.exception.ValidationException;
import com.syntecxhub.library_management_system.service.BookService;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Scanner;

@Component
public class LibraryCli {

    private final BookService bookService;
    private final Scanner scanner = new Scanner(System.in);

    public LibraryCli(BookService bookService) {
        this.bookService = bookService;
    }

    public void start() {
        boolean exit = false;
        while (!exit) {
            printMenu();
            String choice = scanner.nextLine();
            switch (choice) {
                case "1" -> handleAddBook();
                case "2" -> handleRemoveBook();
                case "3" -> handleListBooks();
                case "4" -> handleSearchByTitle();
                case "5" -> handleSearchByAuthor();
                case "6" -> handleSearchByIsbn();
                case "0" -> {
                    System.out.println("Exiting Library Management System. Goodbye!");
                    exit = true;
                }
                default -> System.out.println("Invalid choice. Please enter a valid option.");
            }
            if (!exit) {
                System.out.println();
                System.out.print("Press Enter to continue...");
                scanner.nextLine();
            }
        }
    }

    private void printMenu() {
        System.out.println("=====================================");
        System.out.println("        Library Management CLI       ");
        System.out.println("=====================================");
        System.out.println("1. Add Book");
        System.out.println("2. Remove Book by ID");
        System.out.println("3. List All Books");
        System.out.println("4. Search Books by Title");
        System.out.println("5. Search Books by Author");
        System.out.println("6. Search Book by ISBN");
        System.out.println("0. Exit");
        System.out.print("Enter your choice: ");
    }

    private void handleAddBook() {
        try {
            System.out.print("Enter title: ");
            String title = scanner.nextLine();

            System.out.print("Enter author: ");
            String author = scanner.nextLine();

            System.out.print("Enter ISBN: ");
            String isbn = scanner.nextLine();

            System.out.print("Enter published year: ");
            String year = scanner.nextLine();

            BookRequest request = new BookRequest(title, author, isbn, year);
            Book book = bookService.addBook(request);
            System.out.println("Book added successfully with ID: " + book.getId());
        } catch (ValidationException | DuplicateIsbnException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void handleRemoveBook() {
        System.out.print("Enter book ID to remove: ");
        String id = scanner.nextLine();
        try {
            bookService.removeBookById(id);
            System.out.println("Book removed successfully.");
        } catch (BookNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void handleListBooks() {
        List<Book> books = bookService.listAllBooks();
        if (books.isEmpty()) {
            System.out.println("No books found.");
            return;
        }
        System.out.println("Listing all books:");
        for (Book book : books) {
            printBook(book);
        }
    }

    private void handleSearchByTitle() {
        System.out.print("Enter part of the title to search: ");
        String title = scanner.nextLine();
        try {
            List<Book> books = bookService.searchByTitle(title);
            if (books.isEmpty()) {
                System.out.println("No books found matching the title.");
            } else {
                System.out.println("Books matching the title:");
                books.forEach(this::printBook);
            }
        } catch (ValidationException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void handleSearchByAuthor() {
        System.out.print("Enter part of the author name to search: ");
        String author = scanner.nextLine();
        try {
            List<Book> books = bookService.searchByAuthor(author);
            if (books.isEmpty()) {
                System.out.println("No books found matching the author.");
            } else {
                System.out.println("Books matching the author:");
                books.forEach(this::printBook);
            }
        } catch (ValidationException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void handleSearchByIsbn() {
        System.out.print("Enter ISBN to search: ");
        String isbn = scanner.nextLine();
        try {
            Book book = bookService.searchByIsbn(isbn);
            System.out.println("Book found:");
            printBook(book);
        } catch (ValidationException | BookNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void printBook(Book book) {
        System.out.println("-------------------------------------");
        System.out.println("ID:      " + book.getId());
        System.out.println("Title:   " + book.getTitle());
        System.out.println("Author:  " + book.getAuthor());
        System.out.println("ISBN:    " + book.getIsbn());
        System.out.println("Year:    " + book.getPublishedYear());
    }
}
