package com.example.transactionService.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.example.transactionService.client.AccountClient;
import com.example.transactionService.entity.Transaction;
import com.example.transactionService.repository.TransactionRepository;
import com.example.events.TransferEvents;


@Service
public class TransactionService {
    
    private final TransactionRepository transactionRepository;
    private final AccountClient accountClient;
    private final KafkaTemplate<String, TransferEvents> kafkaTemplate;

    public TransactionService(TransactionRepository transactionRepository, AccountClient accountClient, KafkaTemplate<String, TransferEvents> kafkaTemplate){
        this.transactionRepository = transactionRepository;
        this.accountClient = accountClient;
        this.kafkaTemplate = kafkaTemplate;
    }

    public Transaction deposit(Transaction transaction){
        // transaction.setTransactionId(UUID.randomUUID().toString());
        transaction.setTransactionType("DEPOSIT");
        transaction.setStatus("SUCCESS");
        transaction.setCreatedAt(LocalDateTime.now());

        return transactionRepository.save(transaction);
    }

    public Transaction transfer(Transaction transaction){
        // // 1️⃣ Debit sender
        // accountClient.debit(transaction.getFromAccount(), transaction.getAmount());

        // // 2️⃣ Credit receiver
        // accountClient.credit(transaction.getToAccount(), transaction.getAmount());

        // Kafka
        TransferEvents event = new TransferEvents(
            transaction.getFromAccount(),
            transaction.getToAccount(),
            transaction.getAmount()
        );

        
        kafkaTemplate.send(event);
        

        // Save transaction
        transaction.setTransactionType("TRANSFER");
        transaction.setStatus("PENDING");
        transaction.setCreatedAt(LocalDateTime.now());

        return transactionRepository.save(transaction);
    }

    public List<Transaction> getTransactions(String accountNumber){
        return transactionRepository.findByFromAccountOrToAccount(accountNumber, accountNumber);
    }
}
