package com.project.library.library_management.data.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(
        name = "books",
        uniqueConstraints = {
                @UniqueConstraint(name = "unique_book_isbn", columnNames = "isbn")
        }
)
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long sid;

    @Column(nullable = false, length = 255)
    private String title;

    @Column(length = 20, unique = true)
    private String isbn;

    @Column(name = "publication_date")
    private LocalDate publicationDate;

    // --- Relationship: Many books belong to one author ---
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "author_sid", nullable = false)
    private Author author;



    // Constructors
    public Book() {}

    public Book(String title, String isbn, LocalDate publicationDate, Author author) {
        this.title = title;
        this.isbn = isbn;
        this.publicationDate = publicationDate;
        this.author = author;
    }

    // Getter / Setter
    public Long getSid() {
        return sid;
    }

    public void setSid(Long sid) {
        this.sid = sid;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public LocalDate getPublicationDate() {
        return publicationDate;
    }

    public void setPublicationDate(LocalDate publicationDate) {
        this.publicationDate = publicationDate;
    }

    public Author getAuthor() {
        return author;
    }

    public void setAuthor(Author author) {
        this.author = author;
    }


}
