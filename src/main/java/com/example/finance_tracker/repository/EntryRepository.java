package com.example.finance_tracker.repository;

import com.example.finance_tracker.model.Entry;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EntryRepository extends JpaRepository<Entry, Long> {
}
