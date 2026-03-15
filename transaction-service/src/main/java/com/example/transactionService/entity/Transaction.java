package com.example.transactionService.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

import jakarta.persistence.*;

@Entity
public class Transaction {
    
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(unique = true)
    private String transactionId;
    private String fromAccount;
    private String toAccount;
    private String transactionType;
    private BigDecimal amount;
    private String currency;
    private String status;
    private LocalDateTime createdAt;
    private String reference;

    // Setter
    public void setTransactionId(String transactionId){
        this.transactionId = transactionId;
    }

    public void setFromAccount(String fromAccount){
        this.fromAccount = fromAccount;
    }

    public void setToAccount(String toAccount){
        this.toAccount = toAccount;
    }

    public void setTransactionType(String transactionType){
        this.transactionType = transactionType;
    }

    public void setAmount(BigDecimal amount){
        this.amount = amount;
    }

    public void setCurrency(String currency){
        this.currency = currency;
    }

    public void setStatus(String status){
        this.status = status;
    }

    public void setCreatedAt(LocalDateTime createdAt){
        this.createdAt = createdAt;
    }

    public void setReference(String reference){
        this.reference = reference;
    }

    // Getters
    public String getTransactionId(){
        return transactionId;
    }

    public String getFromAccount(){
        return fromAccount;
    }

    public String getToAccount(){
        return toAccount;
    }

    public String getTransactionType(){
        return transactionType;
    }

    public BigDecimal getAmount(){
        return amount;
    }

    public String getCurrency(){
        return currency;
    }

    public String getStatus(){
        return status;
    }

    public LocalDateTime getCreatedAt(){
        return createdAt;
    }

    public String getReference(){
        return reference;
    }
}
