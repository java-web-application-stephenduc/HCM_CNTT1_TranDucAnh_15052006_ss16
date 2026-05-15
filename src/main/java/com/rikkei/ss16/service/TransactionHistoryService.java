package com.rikkei.ss16.service;

import com.rikkei.ss16.repository.TransactionHistoryRepository;
import org.springframework.stereotype.Service;

@Service
public class TransactionHistoryService {
    private final TransactionHistoryRepository transactionHistoryRepository;

    public TransactionHistoryService(TransactionHistoryRepository transactionHistoryRepository) {
        this.transactionHistoryRepository = transactionHistoryRepository;
    }

}

