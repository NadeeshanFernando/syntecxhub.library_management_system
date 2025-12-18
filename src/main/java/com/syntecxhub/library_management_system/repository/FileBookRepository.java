package com.syntecxhub.library_management_system.repository;

import com.syntecxhub.library_management_system.domain.Book;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Repository;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class FileBookRepository implements BookRepository {

    private static final String DEFAULT_FILE_NAME = "books.json";

    private final ObjectMapper objectMapper;
    private final File storageFile;
    private final List<Book> books = new ArrayList<>();

    public FileBookRepository(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
        this.storageFile = new File(DEFAULT_FILE_NAME);
        loadFromFile();
    }

    @Override
    public synchronized List<Book> findAll() {
        return new ArrayList<>(books);
    }

    @Override
    public synchronized Optional<Book> findById(String id) {
        return books.stream()
                .filter(book -> book.getId().equals(id))
                .findFirst();
    }

    @Override
    public synchronized Optional<Book> findByIsbn(String isbn) {
        return books.stream()
                .filter(book -> book.getIsbn().equalsIgnoreCase(isbn))
                .findFirst();
    }

    @Override
    public synchronized List<Book> findByTitleContainsIgnoreCase(String titlePart) {
        String q = titlePart.toLowerCase();
        return books.stream()
                .filter(book -> book.getTitle() != null && book.getTitle().toLowerCase().contains(q))
                .toList();
    }

    @Override
    public synchronized List<Book> findByAuthorContainsIgnoreCase(String authorPart) {
        String q = authorPart.toLowerCase();
        return books.stream()
                .filter(book -> book.getAuthor() != null && book.getAuthor().toLowerCase().contains(q))
                .toList();
    }

    @Override
    public synchronized Book save(Book book) {
        // If updating existing
        books.removeIf(b -> b.getId().equals(book.getId()));
        books.add(book);
        persistToFile();
        return book;
    }

    @Override
    public synchronized void deleteById(String id) {
        books.removeIf(book -> book.getId().equals(id));
        persistToFile();
    }

    private void loadFromFile() {
        if (!storageFile.exists()) {
            return;
        }
        try {
            List<Book> loaded = objectMapper.readValue(storageFile, new TypeReference<List<Book>>() {});
            books.clear();
            books.addAll(loaded);
        } catch (IOException e) {
            System.err.println("Failed to load books from file: " + e.getMessage());
        }
    }

    private void persistToFile() {
        try {
            objectMapper.writerWithDefaultPrettyPrinter().writeValue(storageFile, books);
        } catch (IOException e) {
            System.err.println("Failed to save books to file: " + e.getMessage());
        }
    }
}

