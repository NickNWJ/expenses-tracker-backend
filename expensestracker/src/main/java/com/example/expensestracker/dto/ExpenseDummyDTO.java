package com.example.expensestracker.dto;

import java.math.BigDecimal;

public class ExpenseDummyDTO {

    private Long id;
    private BigDecimal amount;
    private String category;
    private String date;

    public ExpenseDummyDTO(Long id, BigDecimal amount, String category, String date) {
        this.id = id;
        this.amount = amount;
        this.category = category;
        this.date = date;
    }

    // getters only (no setters needed)
    public Long getId() { return id; }
    public BigDecimal getAmount() { return amount; }
    public String getCategory() { return category; }
    public String getDate() { return date; }
}