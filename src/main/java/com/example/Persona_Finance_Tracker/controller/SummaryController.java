package com.example.Persona_Finance_Tracker.controller;



import com.example.Persona_Finance_Tracker.entity.EntryType;
import com.example.Persona_Finance_Tracker.repository.EntryRepository;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/summary")
public class SummaryController {

    private final EntryRepository repository;

    public SummaryController(EntryRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public Map<String, Double> summary() {
        double income = repository.findByType(EntryType.INCOME)
                .stream().mapToDouble(e -> e.getAmount()).sum();

        double expense = repository.findByType(EntryType.EXPENSE)
                .stream().mapToDouble(e -> e.getAmount()).sum();

        return Map.of(
                "totalIncome", income,
                "totalExpense", expense,
                "balance", income - expense
        );
    }
}
