package com.example.AccountService.service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.example.AccountService.repository.*;
import com.example.AccountService.entity.*;

@Service
public class AccountService{
    
    private final AccountRepository repository;

    public AccountService(AccountRepository repository){
        this.repository = repository;
    }

    public Account createAccount(Account account){
        account.setCreatedAt(LocalDateTime.now());
        account.setStatus("ACTIVE");
        account.setBalance(BigDecimal.ZERO);

        return repository.save(account);
    }

    public void debit(String accountNumber, BigDecimal amount) {

        Account account = repository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new RuntimeException("Account not found"));

        if (account.getBalance().compareTo(amount) < 0) {
            throw new RuntimeException("Insufficient balance");
        }

        account.setBalance(account.getBalance().subtract(amount));

        repository.save(account);
    }

    public void credit(String accountNumber, BigDecimal amount) {

        Account account = repository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new RuntimeException("Account not found"));

        account.setBalance(account.getBalance().add(amount));

        repository.save(account);
    }

    public Account getAccount(UUID id){
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Account not found"));
    }
} 