package com.example.expensestracker.controller;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.expensestracker.dto.ExpenseDummyDTO;

@RestController
@RequestMapping("/api/v1/expenses")
@CrossOrigin(origins = "http://localhost:3000")
public class ExpenseDummyController {

    @GetMapping("/dummy")
    public List<ExpenseDummyDTO> getDummyExpenses() {

        return List.of(
            new ExpenseDummyDTO(1L, new BigDecimal("12.50"), "Food", "2026-01-01"),
            new ExpenseDummyDTO(2L, new BigDecimal("30.00"), "Transport", "2026-01-02"),
            new ExpenseDummyDTO(3L, new BigDecimal("8.90"), "Coffee", "2026-01-03")
        );
    }
}