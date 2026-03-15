package com.example.transactionService.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.transactionService.entity.Transaction;
import com.example.transactionService.service.TransactionService;

@RestController
@RequestMapping("/transactions")
public class TransactionController {
    
    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService){
        this.transactionService = transactionService;
    }

    @PostMapping("/deposit")
    public Transaction deposit(@RequestBody Transaction transaction){
        return transactionService.deposit(transaction);
    }

    
    @PostMapping("/transfer")
    public Transaction transfer(@RequestBody Transaction transaction){
        return transactionService.transfer(transaction);
    }

    @GetMapping("/{accountNumber}")
    public List<Transaction> history(@PathVariable String accountNumber){
        return transactionService.getTransactions(accountNumber);
    }
}
