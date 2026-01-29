package com.example.Persona_Finance_Tracker.repository;


import com.example.Persona_Finance_Tracker.entity.Entry;
import com.example.Persona_Finance_Tracker.entity.EntryType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface EntryRepository extends JpaRepository<Entry, Long> {

    List<Entry> findByCategory(String category);

    List<Entry> findByType(EntryType type);
}
