package com.example.rewardsapi.repository;

import com.example.rewardsapi.model.Transaction;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Repository
public class TransactionRepository {

    public List<Transaction> findAll() {
        return List.of(
                new Transaction(1L, "C101", "Alice", BigDecimal.valueOf(120), LocalDate.of(2026, 1, 10)),
                new Transaction(2L, "C101", "Alice", BigDecimal.valueOf(75), LocalDate.of(2026, 1, 15)),
                new Transaction(3L, "C101", "Alice", BigDecimal.valueOf(45), LocalDate.of(2026, 2, 12)),
                new Transaction(4L, "C101", "Alice", BigDecimal.valueOf(130), LocalDate.of(2026, 3, 5)),

                new Transaction(5L, "C102", "Bob", BigDecimal.valueOf(51), LocalDate.of(2026, 1, 11)),
                new Transaction(6L, "C102", "Bob", BigDecimal.valueOf(110), LocalDate.of(2026, 2, 9)),
                new Transaction(7L, "C102", "Bob", BigDecimal.valueOf(90), LocalDate.of(2026, 2, 18)),
                new Transaction(8L, "C102", "Bob", BigDecimal.valueOf(150), LocalDate.of(2026, 3, 22)),

                new Transaction(9L, "C103", "Charlie", BigDecimal.valueOf(200), LocalDate.of(2026, 1, 3)),
                new Transaction(10L, "C103", "Charlie", BigDecimal.valueOf(99), LocalDate.of(2026, 2, 14)),
                new Transaction(11L, "C103", "Charlie", BigDecimal.valueOf(101), LocalDate.of(2026, 3, 1)),
                new Transaction(12L, "C103", "Charlie", BigDecimal.valueOf(49), LocalDate.of(2026, 3, 28))
        );
    }
}
