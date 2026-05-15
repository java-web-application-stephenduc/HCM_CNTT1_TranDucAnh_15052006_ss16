package com.rikkei.ss16.repository;

import com.rikkei.ss16.entity.TransactionHistory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface TransactionHistoryRepository extends JpaRepository<TransactionHistory, Long> {
    Page<TransactionHistory> findTransactionHistoriesById(Long id, Pageable pageable);

    @Query("SELECT t FROM TransactionHistory t WHERE t.amount > 1000")
    Page<TransactionHistory> findTransactionHistoriesByAmount(Pageable pageable);
}
