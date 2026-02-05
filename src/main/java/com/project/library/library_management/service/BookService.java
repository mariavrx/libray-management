package com.project.library.library_management.service;

import com.project.library.library_management.data.model.Book;

import java.util.List;

public interface BookService {

    List<Book> findAll();

    Book findById(Long id);

    Book save(Book book);

    void deleteById(Long id);
}
