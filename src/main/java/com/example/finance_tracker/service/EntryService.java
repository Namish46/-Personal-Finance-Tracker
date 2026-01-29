package com.example.finance_tracker.service;

import com.example.finance_tracker.model.Entry;
import com.example.finance_tracker.repository.EntryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.finance_tracker.dto.SummaryDTO;
import java.util.List;
import java.util.List;
import java.util.Optional;

@Service
public class EntryService {

    @Autowired
    private EntryRepository entryRepository;

    public Entry saveEntry(Entry entry) {
        return entryRepository.save(entry);
    }

    public List<Entry> getAllEntries() {
        return entryRepository.findAll();
    }

    public Optional<Entry> getEntryById(Long id) {
        return entryRepository.findById(id);
    }
    public Entry updateEntry(Long id, Entry updatedEntry) {
        return entryRepository.findById(id)
                .map(existingEntry -> {
                    existingEntry.setAmount(updatedEntry.getAmount());
                    existingEntry.setCategory(updatedEntry.getCategory());
                    existingEntry.setType(updatedEntry.getType());
                    existingEntry.setDate(updatedEntry.getDate());
                    existingEntry.setDescription(updatedEntry.getDescription());
                    return entryRepository.save(existingEntry);
                })
                .orElse(null);
    }
    public void deleteEntry(Long id) {
        entryRepository.deleteById(id);
    }

    public SummaryDTO getSummary() {
        List<Entry> entries = entryRepository.findAll();
        double totalIncome = entries.stream()
                .filter(e -> e.getType().equalsIgnoreCase("income"))
                .mapToDouble(Entry::getAmount)
                .sum();
        double totalExpense = entries.stream()
                .filter(e -> e.getType().equalsIgnoreCase("expense"))
                .mapToDouble(Entry::getAmount)
                .sum();
        return new SummaryDTO(totalIncome, totalExpense);
    }



}


