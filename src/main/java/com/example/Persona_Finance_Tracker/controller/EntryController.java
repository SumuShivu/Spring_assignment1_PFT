package com.example.Persona_Finance_Tracker.controller;


import com.example.Persona_Finance_Tracker.dto.EntryRequestDto;
import com.example.Persona_Finance_Tracker.entity.Entry;
import com.example.Persona_Finance_Tracker.service.EntryService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/entries")
public class EntryController {

    @Autowired
    private EntryService service;

    @PostMapping
    public Entry create(@RequestBody @Valid EntryRequestDto dto) {
        return service.createEntry(dto);
    }

    @GetMapping
    public ResponseEntity<List<Entry>> getAllEntries() {
        return ResponseEntity.ok(service.getAllEntries());
    }


    @GetMapping("/{id}")
    public Entry getById(@PathVariable Long id) {
        return service.getEntryById(id);
    }

    @PutMapping("/{id}")
    public Entry update(@PathVariable Long id, @RequestBody @Valid EntryRequestDto dto) {
        return service.updateEntry(id, dto);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.deleteEntry(id);
        return "Deleted successfully";
    }

    @GetMapping("/filter")
    public List<Entry> filter(
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String type) {
        if (category != null) return service.getByCategory(category);
        if (type != null) return service.getByType(type);
        return service.getAllEntries();
    }

    @GetMapping("/summary")
    public Map<String, Double> getSummary() {
        return service.getSummary();
    }
}
