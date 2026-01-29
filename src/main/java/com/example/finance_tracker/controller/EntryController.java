package com.example.finance_tracker.controller;

import com.example.finance_tracker.model.Entry;
import com.example.finance_tracker.service.EntryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.finance_tracker.dto.SummaryDTO;
import java.util.List;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/entries")
public class EntryController {

    @Autowired
    private EntryService entryService;

    @PostMapping
    public Entry createEntry(@RequestBody Entry entry) {
        return entryService.saveEntry(entry);
    }

    @GetMapping
    public List<Entry> getAllEntries() {
        return entryService.getAllEntries();
    }

    @GetMapping("/{id}")
    public Entry getEntryById(@PathVariable Long id) {
        Optional<Entry> entry = entryService.getEntryById(id);
        return entry.orElse(null);
    }
    @PutMapping("/{id}")
    public Entry updateEntry(
            @PathVariable Long id,
            @RequestBody Entry entry
    ) {
        return entryService.updateEntry(id, entry);
    }
    @DeleteMapping("/{id}")
    public String deleteEntry(@PathVariable Long id) {
        entryService.deleteEntry(id);
        return "Entry deleted successfully";
    }
    @GetMapping("/summary")
    public SummaryDTO getSummary() {
        return entryService.getSummary();
    }


}



