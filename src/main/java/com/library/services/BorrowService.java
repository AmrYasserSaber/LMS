package com.library.services;

import com.library.models.BorrowRecord;
import com.library.repositories.BorrowRepository;

import java.time.LocalDate;
import java.util.List;

public class BorrowService {
    private final BorrowRepository borrowRepository;

    public BorrowService(BorrowRepository borrowRepository) {
        this.borrowRepository = borrowRepository;
    }

    public BorrowRecord create(BorrowRecord record) {
        return borrowRepository.save(record);
    }

    public List<BorrowRecord> list() {
        return borrowRepository.findAll();
    }

    public List<BorrowRecord> listActiveByUser(String userId) {
        return borrowRepository.findActiveByUserId(userId);
    }

    public boolean hasActiveBorrowForBook(String userId, String bookId) {
        return borrowRepository.existsActiveByUserIdAndBookId(userId, bookId);
    }

    public BorrowRecord returnBook(String recordId) {
        BorrowRecord record = borrowRepository.findById(recordId).orElseThrow(() -> new IllegalArgumentException("Borrow record not found: " + recordId));
        if (!record.isReturned()) {
            record.markReturned(LocalDate.now());
            borrowRepository.save(record);
        }
        return record;
    }
}
