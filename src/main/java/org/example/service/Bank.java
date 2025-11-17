package org.example.service;

import org.example.customizeexception.InvalidNameException;
import org.example.model.Account;

import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;
import org.example.customizeexception.AccountNotFoundException;
public class Bank {


    private final Map<String, Account> accounts = new ConcurrentHashMap<>();
    private final Random rnd = new Random();


    public Account createAccount(String name) throws InvalidNameException {
        if (name == null || name.isEmpty()) throw new InvalidNameException("Name cannot be empty");
        String prefix = name.substring(0, 1).toUpperCase();
        String accNo = prefix + (1000 + rnd.nextInt(9000));
        Account acc = new Account(accNo, name);
        accounts.put(accNo, acc);
        return acc;
    }


    public Account getAccount(String accNo) throws AccountNotFoundException {

        return accounts.values().stream()
                .filter(a -> a.getAccountNumber().equals(accNo))   // lambda
                .findFirst()                                       // Optional
                .orElseThrow(() ->
                        new AccountNotFoundException("Account not found: " + accNo));
    }

    public void deposit(String accNo, double amt) throws AccountNotFoundException {
        getAccount(accNo).deposit(amt);
    }


    public void withdraw(String accNo, double amt) throws AccountNotFoundException {
        getAccount(accNo).withdraw(amt);
    }


    public void transfer(String from, String to, double amt) throws AccountNotFoundException {
        Account src = getAccount(from);
        Account dst = getAccount(to);


        synchronized (src) {
            synchronized (dst) {
                src.withdraw(amt);
                dst.deposit(amt);
            }
        }
    }


    public void showBalance(String accNo) throws AccountNotFoundException {
        Account a = getAccount(accNo);
        System.out.println("Balance: " + a.getBalance());
    }
}