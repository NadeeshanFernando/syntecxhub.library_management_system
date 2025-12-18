package com.syntecxhub.library_management_system.repository;

import com.syntecxhub.library_management_system.domain.Book;

import java.util.List;
import java.util.Optional;

public interface BookRepository {

    List<Book> findAll();

    Optional<Book> findById(String id);

    Optional<Book> findByIsbn(String isbn);

    List<Book> findByTitleContainsIgnoreCase(String titlePart);

    List<Book> findByAuthorContainsIgnoreCase(String authorPart);

    Book save(Book book);

    void deleteById(String id);
}
