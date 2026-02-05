package com.project.library.library_management.data.repository;

import com.project.library.library_management.data.model.Author;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuthorRepository extends JpaRepository<Author, Long> {
}
