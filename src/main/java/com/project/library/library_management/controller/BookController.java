package com.project.library.library_management.web.controller;

import com.project.library.library_management.data.model.Author;
import com.project.library.library_management.data.model.Book;
import com.project.library.library_management.service.AuthorService;
import com.project.library.library_management.service.BookService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/books")
public class BookController {

    private final BookService bookService;
    private final AuthorService authorService;

    public BookController(BookService bookService,
                          AuthorService authorService) {
        this.bookService = bookService;
        this.authorService = authorService;
    }

    // LIST BOOKS
    @GetMapping
    public String listBooks(Model model) {
        model.addAttribute("books", bookService.findAll());
        return "books/list"; // templates/books/list.html
    }

    // SHOW CREATE FORM
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("book", new Book());
        model.addAttribute("authors", authorService.findAll());
        return "books/form"; // templates/books/form.html
    }

    // SHOW EDIT FORM
    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable Long id, Model model) {
        Book book = bookService.findById(id); // should throw if not found
        model.addAttribute("book", book);
        model.addAttribute("authors", authorService.findAll());
        return "books/form";
    }

    // CREATE / UPDATE BOOK
    @PostMapping
    public String saveBook(@ModelAttribute("book") Book book,
                           @RequestParam("authorId") Long authorId) {

        Author author = authorService.findById(authorId);
        book.setAuthor(author);

        bookService.save(book);
        return "redirect:/books";
    }

    // DELETE BOOK
    @PostMapping("/{id}/delete")
    public String deleteBook(@PathVariable Long id) {
        bookService.deleteById(id);
        return "redirect:/books";
    }
}
