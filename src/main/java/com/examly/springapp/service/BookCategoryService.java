package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.BookCategory;
import com.examly.springapp.repository.BookCategoryRepo;

@Service
public class BookCategoryService {

    private final BookCategoryRepo repo;

    public BookCategoryService(BookCategoryRepo repo) {
        this.repo = repo;
    }

    // CREATE / UPDATE
    public BookCategory create(BookCategory category) {
        return repo.save(category);
    }

    // READ ALL
    public List<BookCategory> getAll() {
        return repo.findAll();
    }

    // READ BY ID (no orElse)
    public Optional<BookCategory> getById(Long id) {
        return repo.findById(id);
    }

    // DELETE
    public void deleteById(Long id) {
        repo.deleteById(id);
    }

    // PAGINATION (Day-9)
    public Page<BookCategory> getPaginatedCategories(int page, int size) {
        Pageable pageable =
                PageRequest.of(page, size, Sort.by("categoryId").ascending());

        return repo.findAll(pageable);
    }
}