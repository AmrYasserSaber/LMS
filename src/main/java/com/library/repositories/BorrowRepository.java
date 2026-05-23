package com.library.repositories;

import com.library.models.BorrowRecord;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class BorrowRepository {
    private final Map<String, BorrowRecord> recordsById = new LinkedHashMap<>();

    public BorrowRecord save(BorrowRecord record) {
        recordsById.put(record.getId(), record);
        return record;
    }

    public Optional<BorrowRecord> findById(String id) {
        return Optional.ofNullable(recordsById.get(id));
    }

    public List<BorrowRecord> findAll() {
        return new ArrayList<>(recordsById.values());
    }

    public List<BorrowRecord> findActiveByUserId(String userId) {
        return recordsById.values().stream()
                .filter(r -> r.getUserId().equals(userId) && !r.isReturned())
                .collect(Collectors.toList());
    }

    public List<BorrowRecord> findActiveByBookId(String bookId) {
        return recordsById.values().stream()
                .filter(r -> r.getBookId().equals(bookId) && !r.isReturned())
                .collect(Collectors.toList());
    }

    public boolean existsActiveByUserIdAndBookId(String userId, String bookId) {
        return recordsById.values().stream()
                .anyMatch(r -> r.getUserId().equals(userId) && r.getBookId().equals(bookId) && !r.isReturned());
    }
}
