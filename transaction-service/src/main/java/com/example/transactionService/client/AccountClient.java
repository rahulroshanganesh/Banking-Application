package com.example.transactionService.client;

import java.math.BigDecimal;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;


@FeignClient(name = "ACCOUNT-SERVICE")
public interface AccountClient {
    
    @PutMapping("/accounts/debit/{accountNumber}")
    void debit(@PathVariable String accountNumber, @RequestParam BigDecimal amount);

    @PutMapping("/accounts/credit/{accountNumber}")
    void credit(@PathVariable String accountNumber, @RequestParam BigDecimal amount);
}
