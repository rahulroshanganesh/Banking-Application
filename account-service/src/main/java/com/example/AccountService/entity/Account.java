package com.example.AccountService.entity;

import java.math.BigDecimal;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.LocalDateTime;

@Entity
public class Account{

    @Id
    @GeneratedValue(strategy=GenerationType.UUID)
    private UUID id;

    @Column(unique=true, nullable=false)
    private String accountNumber;

    private String accountHolderName;
    private String email;
    private String phone;
    private String accountType;
    private BigDecimal balance;
    private String status;
    private LocalDateTime createdAt;

    // SETTER
    public void setAccountHolderName(String accountHolderName){
        this.accountHolderName = accountHolderName;
    } 

    public void setEmail(String email){
        this.email = email;
    }

    public void setPhone(String phone){
        this.phone = phone;
    }

    public void setAccountType(String accountType){
        this.accountType = accountType;
    }

    public void setBalance(BigDecimal balance){
        this.balance = balance;
    }

    public void setStatus(String status){
        this.status = status;
    }

    public void setCreatedAt(LocalDateTime createdAt){
        this.createdAt = createdAt;
    }

    public void setAccountNumber(String accountNumber){
        this.accountNumber = accountNumber;
    }

    // GETTER
    public String getAccountHolderName(){
        return accountHolderName;
    } 

    public String getEmail(){
        return email;
    }

    public String getPhone(){
        return phone;
    }

    public String getAccountType(){
        return accountType;
    }

    public BigDecimal getBalance(){
        return balance;
    }

    public String getStatus(){
        return status;
    }

    public LocalDateTime getCreatedAt(){
        return createdAt;
    }

    public String getAccountNumber(){
        return accountNumber;
    }
}