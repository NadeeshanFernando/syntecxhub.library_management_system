package com.syntecxhub.library_management_system.dto;

public class BookRequest {

    private String title;
    private String author;
    private String isbn;
    private String publishedYear; // Keep as String for CLI parsing/validation

    public BookRequest(String title, String author, String isbn, String publishedYear) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.publishedYear = publishedYear;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getIsbn() {
        return isbn;
    }

    public String getPublishedYear() {
        return publishedYear;
    }
}
