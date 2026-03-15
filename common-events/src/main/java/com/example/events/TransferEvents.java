package com.example.events;

import java.math.BigDecimal;

public class TransferEvents {
    
    private String fromAccount;
    private String toAccount;
    private BigDecimal amount;

    public TransferEvents(String fromAccount, String toAccount, BigDecimal amount){
        this.fromAccount = fromAccount;
        this.toAccount = toAccount;
        this.amount = amount;
    }

    // getter and setter
    public void setFromAccount(String fromAccount){
        this.fromAccount = fromAccount;
    }

    public void setToAccount(String toAccount){
        this.toAccount = toAccount;
    }

    public void setAmount(BigDecimal amount){
        this.amount = amount;
    }


    public String getFromAccount(){
        return fromAccount;
    }

    public String getToAccount(){
        return toAccount;
    }

    public BigDecimal getAmount(){
        return amount;
    }
}
