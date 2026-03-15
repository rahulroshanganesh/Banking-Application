package com.example.AccountService.controller;

import java.math.BigDecimal;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.AccountService.entity.Account;
import com.example.AccountService.service.AccountService;

@RestController
@RequestMapping("/accounts")
public class AccountController {
    
    private final AccountService accountService;

    public AccountController(AccountService accountService){
        this.accountService = accountService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Account> get(@PathVariable UUID id){
        return ResponseEntity.ok(accountService.getAccount(id));
    }

    @PostMapping
    public ResponseEntity<Account> create(@RequestBody Account account){
        return ResponseEntity.ok(accountService.createAccount(account));
    }

    @PutMapping("/debit/{accountNumber}")
    public void debit(@PathVariable String accountNumber,
                    @RequestParam BigDecimal amount) {
        accountService.debit(accountNumber, amount);
    }

    @PutMapping("/credit/{accountNumber}")
    public void credit(@PathVariable String accountNumber,
                    @RequestParam BigDecimal amount) {
        accountService.credit(accountNumber, amount);
    }
}
