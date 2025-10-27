package com.example.library.service;

import com.example.library.model.Book;
import java.util.List;

public interface BookService {
    List<Book> findAll();
    List<Book> searchByTitle(String q);
    Book findById(Long id);
    Book save(Book book);
    Book update(Long id, Book book);
    void deleteById(Long id);
}
