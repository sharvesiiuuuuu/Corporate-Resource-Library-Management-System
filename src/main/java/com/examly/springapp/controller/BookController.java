package com.examly.springapp.controller;

import java.util.List;
import java.util.Optional;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import com.examly.springapp.model.Book;
import com.examly.springapp.service.BookService;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookService service;

    public BookController(BookService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Book> add(@RequestBody Book book) {
        return new ResponseEntity<>(service.save(book), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Book>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        Optional<Book> book = service.getById(id);
        return book.isPresent()
                ? ResponseEntity.ok(book.get())
                : ResponseEntity.notFound().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody Book book) {
        Optional<Book> existing = service.getById(id);
        if (!existing.isPresent()) return ResponseEntity.notFound().build();
        book.setBookId(id);
        return ResponseEntity.ok(service.save(book));
    }

    @GetMapping("/category/{name}")
    public ResponseEntity<List<Book>> getByCategory(@PathVariable String name) {
        return ResponseEntity.ok(service.getByCategory(name));
    }

    @GetMapping("/title/{title}")
    public ResponseEntity<?> getByTitle(@PathVariable String title) {
        List<Book> books = service.getByTitle(title);
        if (books.isEmpty())
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No book found with title: " + title);
        return ResponseEntity.ok(books);
    }
}