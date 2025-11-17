package org.example;

import org.example.model.Account;
import org.example.service.Bank;

import java.util.Scanner;
import org.example.customizeexception.InvalidNameException;
import org.example.customizeexception.AccountNotFoundException;
/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {

        System.out.println( "Hello World!" );


        Bank bank = new Bank();
        Scanner sc = new Scanner(System.in);

        boolean running = true;

        while (running) {
            showMainMenu();
            int choice = readInt(sc);

            switch (choice) {

                case 1: // CREATE ACCOUNT
                    System.out.print("Enter name: ");
                    String name = sc.nextLine();

                    try {
                        Account acc = bank.createAccount(name);
                        System.out.println("Account created!");
                        System.out.println("Account Number: " + acc.getAccountNumber());
                    } catch (InvalidNameException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;

                case 2: // ACCOUNT OPERATIONS
                    System.out.print("Enter account number: ");
                    String accNo = sc.nextLine();

                    try {
                        bank.getAccount(accNo);  // validate

                        boolean back = false;

                        while (!back) {
                            showAccountMenu(accNo);
                            int c = readInt(sc);

                            switch (c) {

                                case 1: // deposit
                                    System.out.print("Enter amount: ");
                                    double dep = readDouble(sc);
                                    try {
                                        bank.deposit(accNo, dep);
                                        System.out.println("Deposit successful.");
                                    } catch (Exception e) {
                                        System.out.println("Deposit failed: " + e.getMessage());
                                    }
                                    break;

                                case 2: // withdraw
                                    System.out.print("Enter amount: ");
                                    double wd = readDouble(sc);
                                    try {
                                        bank.withdraw(accNo, wd);
                                        System.out.println("Withdrawal successful.");
                                    } catch (Exception e) {
                                        System.out.println("Withdrawal failed: " + e.getMessage());
                                    }
                                    break;

                                case 3: // transfer
                                    System.out.print("Destination account: ");
                                    String dest = sc.nextLine();
                                    System.out.print("Amount: ");
                                    double amt = readDouble(sc);

                                    try {
                                        bank.transfer(accNo, dest, amt);
                                        System.out.println("Transfer successful.");
                                    } catch (Exception e) {
                                        System.out.println("Transfer failed: " + e.getMessage());
                                    }
                                    break;

                                case 4: // show balance
                                    try {
                                        bank.showBalance(accNo);
                                    } catch (AccountNotFoundException e) {
                                        System.out.println("Error: " + e.getMessage());
                                    }
                                    break;

                                case 5: // back
                                    back = true;
                                    break;

                                default:
                                    System.out.println("Invalid choice.");
                            }
                        }

                    } catch (AccountNotFoundException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;

                case 3:
                    System.out.println("Exiting... Goodbye!");
                    running = false;
                    break;

                default:
                    System.out.println("Invalid option.");
            }
        }

        sc.close();
    }

    private static void showMainMenu() {
        System.out.println("\n=== Banking System ===");
        System.out.println("1. Create Account");
        System.out.println("2. Account Operations");
        System.out.println("3. Exit");
        System.out.print("Choose: ");
    }

    private static void showAccountMenu(String acc) {
        System.out.println("\n--- Account: " + acc + " ---");
        System.out.println("1. Deposit");
        System.out.println("2. Withdraw");
        System.out.println("3. Transfer");
        System.out.println("4. Show Balance");
        System.out.println("5. Back");
        System.out.print("Choose: ");
    }

    private static int readInt(Scanner sc) {
        while (true) {
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (Exception e) {
                System.out.print("Enter number: ");
            }
        }
    }

    private static double readDouble(Scanner sc) {
        while (true) {
            try {
                return Double.parseDouble(sc.nextLine().trim());
            } catch (Exception e) {
                System.out.print("Enter valid amount: ");
            }
        }



    }
}
