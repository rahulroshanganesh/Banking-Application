package com.example.AccountService.kafka;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.example.AccountService.service.AccountService;
import com.example.events.TransferEvents;

@Service
public class TransferConsumer {
    
    private final AccountService accountService;

    public TransferConsumer(AccountService accountService){
        this.accountService = accountService;
    }

    @KafkaListener(topics="transfer-topic", groupId = "account-group")
    public void consume(TransferEvents event){
        System.out.println("Received Transfer events: "+ event);

        accountService.debit(event.getFromAccount(),  event.getAmount());

        accountService.credit(event.getToAccount(), event.getAmount());
    }

}
