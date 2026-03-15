package com.example.AccountService.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.AccountService.entity.*;

public interface AccountRepository extends JpaRepository<Account, UUID>{
    Optional<Account> findByAccountNumber(String accountNumber);
}