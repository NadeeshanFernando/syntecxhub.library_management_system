package com.syntecxhub.library_management_system.service;

import com.syntecxhub.library_management_system.domain.Book;
import com.syntecxhub.library_management_system.dto.BookRequest;
import com.syntecxhub.library_management_system.exception.BookNotFoundException;
import com.syntecxhub.library_management_system.exception.DuplicateIsbnException;
import com.syntecxhub.library_management_system.exception.ValidationException;
import com.syntecxhub.library_management_system.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.time.Year;
import java.util.List;

@Service
public class BookService {

    private final BookRepository bookRepository;
    private static final int MIN_YEAR = 1500;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public Book addBook(BookRequest request) {
        validateBookRequest(request);

        bookRepository.findByIsbn(request.getIsbn())
                .ifPresent(b -> {
                    throw new DuplicateIsbnException("A book with ISBN " + request.getIsbn() + " already exists.");
                });

        int year = Integer.parseInt(request.getPublishedYear());
        Book book = new Book(request.getTitle().trim(),
                request.getAuthor().trim(),
                request.getIsbn().trim(),
                year);
        return bookRepository.save(book);
    }

    public void removeBookById(String id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new BookNotFoundException("No book found with ID: " + id));
        bookRepository.deleteById(book.getId());
    }

    public List<Book> listAllBooks() {
        return bookRepository.findAll();
    }

    public List<Book> searchByTitle(String titlePart) {
        if (titlePart == null || titlePart.isBlank()) {
            throw new ValidationException("Title search term cannot be empty.");
        }
        return bookRepository.findByTitleContainsIgnoreCase(titlePart);
    }

    public List<Book> searchByAuthor(String authorPart) {
        if (authorPart == null || authorPart.isBlank()) {
            throw new ValidationException("Author search term cannot be empty.");
        }
        return bookRepository.findByAuthorContainsIgnoreCase(authorPart);
    }

    public Book searchByIsbn(String isbn) {
        if (isbn == null || isbn.isBlank()) {
            throw new ValidationException("ISBN cannot be empty.");
        }
        return bookRepository.findByIsbn(isbn)
                .orElseThrow(() -> new BookNotFoundException("No book found with ISBN: " + isbn));
    }

    private void validateBookRequest(BookRequest request) {
        if (request.getTitle() == null || request.getTitle().isBlank()) {
            throw new ValidationException("Title is required.");
        }
        if (request.getAuthor() == null || request.getAuthor().isBlank()) {
            throw new ValidationException("Author is required.");
        }
        if (request.getIsbn() == null || request.getIsbn().isBlank()) {
            throw new ValidationException("ISBN is required.");
        }
        if (!request.getIsbn().matches("[0-9Xx-]+")) {
            throw new ValidationException("ISBN should contain only digits, 'X', or '-'.");
        }
        if (request.getPublishedYear() == null || request.getPublishedYear().isBlank()) {
            throw new ValidationException("Published year is required.");
        }
        int currentYear = Year.now().getValue();
        int year;
        try {
            year = Integer.parseInt(request.getPublishedYear());
        } catch (NumberFormatException e) {
            throw new ValidationException("Published year must be a valid number.");
        }
        if (year < MIN_YEAR || year > currentYear + 1) {
            throw new ValidationException("Published year must be between " + MIN_YEAR + " and " + (currentYear + 1) + ".");
        }
    }
}

