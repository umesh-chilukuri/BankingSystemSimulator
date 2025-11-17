package org.example.model;

public class Account {


    private final String accountNumber;
    private final String holderName;
    private double balance;


    public Account(String accNo, String name) {
        this.accountNumber = accNo;
        this.holderName = name;
        this.balance = 0.0;
    }


    public String getAccountNumber() {
        return accountNumber;
    }
    public String getHolderName() {
        return holderName;
    }
    public synchronized double getBalance() {
        return balance;
    }


    public synchronized void deposit(double amount) {
        if (amount <= 0) throw new RuntimeException("Amount must be positive!");
        balance += amount;
    }


    public synchronized void withdraw(double amount) {
        if (amount <= 0) throw new RuntimeException("Amount must be positive!");
        if (amount > balance) throw new RuntimeException("Insufficient balance!");
        balance -= amount;
    }
}

