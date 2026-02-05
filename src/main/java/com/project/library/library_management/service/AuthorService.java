package com.project.library.library_management.service;

import com.project.library.library_management.data.model.Author;

import java.util.List;

public interface AuthorService {

    List<Author> findAll();

    Author findById(Long id);

    Author save(Author author);

    void deleteById(Long id);
}
