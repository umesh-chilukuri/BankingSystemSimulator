package org.example.thread;

import org.example.service.Bank;

public class TransactionTask implements Runnable {
    private final Bank bank;
    private final String accNo;
    private final boolean deposit;
    private final double amount;


    public TransactionTask(Bank bank, String accNo, boolean deposit, double amount) {
        this.bank = bank;
        this.accNo = accNo;
        this.deposit = deposit;
        this.amount = amount;
    }


    @Override
    public void run() {
        // Step 1: Print which thread is running (for clarity)
        String threadName = Thread.currentThread().getName();
        System.out.println("Thread started: " + threadName);
        // Step 2: Print which operation this thread will do
        if (deposit == true) {
            System.out.println("Thread " + threadName + " is going to deposit " + amount + " into account: " + accNo);
        } else {
            System.out.println("Thread " + threadName + " is going to withdraw " + amount + " from account: " + accNo);
        }
        // we are performing actuall operation inside try catch bloack
        try {
            if (deposit == true) {
                // Call bank.deposit() → which is synchronized internally
                bank.deposit(accNo, amount);
                System.out.println("Thread " + threadName + " has successfully deposited " + amount +
                        " into account: " + accNo);
            }
            else {
                bank.withdraw(accNo, amount);
                System.out.println("Thread " + threadName + " has successfully withdrawn " + amount + " from account: " + accNo);
            }

        }
        catch (Exception e) {
            System.out.println("Thread " + threadName + " encountered an error: " + e.getMessage());
        }
        System.out.println("Thread finished: " + threadName);
    }

}

