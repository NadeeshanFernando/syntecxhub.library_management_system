package com.syntecxhub.library_management_system.domain;

import java.util.Objects;
import java.util.UUID;

public class Book {

    private String id;      // UUID as String
    private String title;
    private String author;
    private String isbn;
    private int publishedYear;

    // Default constructor needed for Jackson
    public Book() {
    }

    public Book(String title, String author, String isbn, int publishedYear) {
        this.id = UUID.randomUUID().toString();
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.publishedYear = publishedYear;
    }

    public String getId() {
        return id;
    }

    // If you want to set ID manually (e.g., when loading from file)
    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public int getPublishedYear() {
        return publishedYear;
    }

    public void setPublishedYear(int publishedYear) {
        this.publishedYear = publishedYear;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Book book)) return false;
        return Objects.equals(id, book.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
