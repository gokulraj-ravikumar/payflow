package com.gokul.payflow.service;

import com.gokul.payflow.entity.Transaction;
import com.gokul.payflow.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TransactionService {
    // Spring scans for @Service and injects the required @Repository bean automatically.
    @Autowired
    private TransactionRepository transactionRepository;

    public Transaction sendMoney(Transaction transaction) {
        return transactionRepository.save(transaction);
    }
}
