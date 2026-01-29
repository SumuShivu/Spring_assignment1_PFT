package com.example.Persona_Finance_Tracker.service;

import com.example.Persona_Finance_Tracker.dto.EntryRequestDto;
import com.example.Persona_Finance_Tracker.entity.Entry;
import com.example.Persona_Finance_Tracker.entity.EntryType;
import com.example.Persona_Finance_Tracker.exception.BadRequestException;
import com.example.Persona_Finance_Tracker.exception.ResourceNotFoundException;
import com.example.Persona_Finance_Tracker.repository.EntryRepository;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class EntryService {

    private final EntryRepository entryRepository;

    public EntryService(EntryRepository entryRepository) {
        this.entryRepository = entryRepository;
    }

    // ---------------- CREATE ----------------
    public Entry createEntry(EntryRequestDto dto) {

        if (dto.getAmount() == null || dto.getAmount() <= 0) {
            throw new BadRequestException("Amount must be greater than zero");
        }

        if (dto.getType() == null) {
            throw new BadRequestException("Type is required (INCOME or EXPENSE)");
        }

        EntryType type;
        try {
            type = EntryType.valueOf(dto.getType().toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new BadRequestException("Type must be INCOME or EXPENSE");
        }

        Entry entry = new Entry();
        entry.setAmount(dto.getAmount());
        entry.setCategory(dto.getCategory());
        entry.setDate(dto.getDate());
        entry.setDescription(dto.getDescription());
        entry.setType(type);

        return entryRepository.save(entry);
    }

    // ---------------- READ ----------------
    public List<Entry> getAllEntries() {
        return entryRepository.findAll();
    }

    public Entry getEntryById(Long id) {
        return entryRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Entry not found with id: " + id));
    }

    // ---------------- UPDATE ----------------
    public Entry updateEntry(Long id, EntryRequestDto dto) {

        Entry entry = getEntryById(id); // 404 if not found

        if (dto.getAmount() != null && dto.getAmount() <= 0) {
            throw new BadRequestException("Amount must be greater than zero");
        }

        if (dto.getAmount() != null) entry.setAmount(dto.getAmount());
        if (dto.getCategory() != null) entry.setCategory(dto.getCategory());
        if (dto.getDescription() != null) entry.setDescription(dto.getDescription());
        if (dto.getDate() != null) entry.setDate(dto.getDate());

        if (dto.getType() != null) {
            try {
                entry.setType(EntryType.valueOf(dto.getType().toUpperCase()));
            } catch (IllegalArgumentException e) {
                throw new BadRequestException("Type must be INCOME or EXPENSE");
            }
        }

        return entryRepository.save(entry);
    }

    // ---------------- DELETE ----------------
    public void deleteEntry(Long id) {
        if (!entryRepository.existsById(id)) {
            throw new ResourceNotFoundException("Entry not found with id: " + id);
        }
        entryRepository.deleteById(id);
    }

    // ---------------- FILTERS ----------------
    public List<Entry> getByCategory(String category) {
        return entryRepository.findByCategory(category);
    }

    public List<Entry> getByType(String type) {
        try {
            return entryRepository.findByType(
                    EntryType.valueOf(type.toUpperCase()));
        } catch (IllegalArgumentException e) {
            throw new BadRequestException("Type must be INCOME or EXPENSE");
        }
    }

    // ---------------- SUMMARY ----------------
    public Map<String, Double> getSummary() {

        double totalIncome = entryRepository.findByType(EntryType.INCOME)
                .stream()
                .mapToDouble(Entry::getAmount)
                .sum();

        double totalExpense = entryRepository.findByType(EntryType.EXPENSE)
                .stream()
                .mapToDouble(Entry::getAmount)
                .sum();

        Map<String, Double> summary = new HashMap<>();
        summary.put("totalIncome", totalIncome);
        summary.put("totalExpense", totalExpense);
        summary.put("balance", totalIncome - totalExpense);

        return summary;
    }
}
