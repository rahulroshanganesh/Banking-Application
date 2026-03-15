package com.example.transactionService.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.transactionService.entity.Transaction;

import java.util.List;
import java.util.UUID;

public interface TransactionRepository extends JpaRepository<Transaction, UUID>{
    List<Transaction> findByFromAccountOrToAccount(String from, String to);
}
