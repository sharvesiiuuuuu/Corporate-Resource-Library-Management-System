package com.examly.springapp.model;

import jakarta.persistence.*;

@Entity
public class Borrow {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long borrowId;
    
    public Long getBorrowId() {
        return borrowId;
    }
    
    public void setBorrowId(Long borrowId) {
        this.borrowId = borrowId;
    }
}
