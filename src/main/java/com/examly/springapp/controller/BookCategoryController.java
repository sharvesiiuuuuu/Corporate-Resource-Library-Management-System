package com.examly.springapp.controller;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.examly.springapp.model.BookCategory;
import com.examly.springapp.service.BookCategoryService;
@RestController
@RequestMapping("/api/book-categories")
public class BookCategoryController {
    private final BookCategoryService service;
    public BookCategoryController(BookCategoryService service) {
        this.service = service;
    }
    @PostMapping
    public ResponseEntity<BookCategory> create(@RequestBody BookCategory category) {
        BookCategory saved = service.create(category);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }
    @GetMapping
    public ResponseEntity<List<BookCategory>> getAll() {
        List<BookCategory> categories = service.getAll();
        if (categories.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(categories);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        Optional<BookCategory> category = service.getById(id);
        if (category.isPresent()) {
            return ResponseEntity.ok(category.get());
        }
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("Book category not found");
    }
    @PutMapping("/{id}")
    public ResponseEntity<?> update(
            @PathVariable Long id,
            @RequestBody BookCategory category) {
        Optional<BookCategory> existing = service.getById(id);
       if (!existing.isPresent()) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("Book category not found");
        }
        BookCategory update = existing.get();
        update.setCategoryName(category.getCategoryName());
        return ResponseEntity.ok(service.create(update));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {

        Optional<BookCategory> category = service.getById(id);
        if (!category.isPresent()) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("Book category not found");
        }
        service.deleteById(id);
        return ResponseEntity.ok().build();
    }
    @GetMapping("/page/{page}/{size}")
    public ResponseEntity<Page<BookCategory>> getPaginatedCategories(
            @PathVariable int page,
            @PathVariable int size) {

        return ResponseEntity.ok(
                service.getPaginatedCategories(page, size)
        );
    }
}