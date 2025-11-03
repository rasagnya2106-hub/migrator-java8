package gr.aueb.cf.model;

import java.util.List;
import java.util.ArrayList;
import java.util.Optional;
import java.util.logging.Logger;
import jakarta.validation.constraints.NotNull;

public class Account extends IdentifiableEntity {

    // Attributes
    private User holder = new User(); // Initialize holder with a new User instance
    private String iban; // Attribute to hold the International Bank Account Number
    private double balance; // Attribute to represent the account balance

    // Constructor
    public Account(String iban, double initialBalance) {
        // Initialize the iban with the provided value
        this.iban = iban;
        // Initialize the balance with the provided initial balance
        this.balance = initialBalance;
    }

    // Getter for holder
    public User getHolder() {
        return holder;
    }

    // Setter for holder
    public void setHolder(User holder) {
        this.holder = holder;
    }

    // Getter for iban
    public String getIban() {
        return iban;
    }

    // Setter for iban
    public void setIban(String iban) {
        this.iban = iban;
    }

    // Getter for balance
    public double getBalance() {
        return balance;
    }

    // Setter for balance
    public void setBalance(double balance) {
        this.balance = balance;
    }

    // Method to deposit money into the account
    public void deposit(double amount) {
        if (amount > 0) {
            balance = balance + amount; // Increase balance by the deposit amount
        } else {
            // Handle error for negative deposit
        }
    }

    // Method to withdraw money from the account
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance = balance - amount; // Decrease balance by the withdrawal amount
        } else {
            // Handle error for insufficient funds or negative withdrawal
        }
    }

    // Method to check the current balance
    public double checkBalance() {
        return balance;
    }

    public class Account {
        public Account() {
            // Constructor with no parameters
            // No logic or initialization code
        }
    }

    public class Account {
        private User holder;
        private String iban;
        private double balance;

        public Account(User holder, String iban, double balance) {
            this.holder = holder;
            this.iban = iban;
            this.balance = balance;
        }
    }

    public void deposit(double amount) throws InsufficientAmountException {
        if (amount <= 0) {
            throw new InsufficientAmountException(amount);
        }
        balance += amount;
    }

    public class InsufficientAmountException extends Exception {
        public InsufficientAmountException(double amount) {
            super("Insufficient amount: " + amount);
        }
    }

    public double getBalance() {
        return balance;
    }

    public class User {
        // Private field declaration
        private User holder;

        // Public method definition
        public User getHolder() {
            // Return the value of the holder field
            return holder;
        }
    }

    public class Account {
        // Private field declaration
        private String iban;

        // Public method definition
        public String getIban() {
            // Return the value of the iban field
            return iban;
        }
    }

    protected boolean isSsnValid(String ssn) {
        if (ssn == null || getHolder().getSsn() == null) {
            return false;
        }
        return holder.getSsn().equals(ssn);
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void setHolder(User holder) {
        this.holder = holder;
    }

    public void setIban(String iban) {
        this.iban = iban;
    }

    public class Account {
        
        // Fields
        private Object holder; // holder is an instance of a class with a toString() method
        private String iban; // International Bank Account Number
        private double balance; // Account balance

        // Method: toString
        @Override
        public String toString() {
            // Create a string representation of the Account object
            return "Account{" +
                   "holder=" + holder.toString() + // Call toString() on holder
                   ", iban='" + iban + "'" + // Enclose iban in single quotes
                   ", balance=" + balance + // Include balance as is
                   "}";
        }
        
        public void setIban(String iban) {
            this.iban = iban;
        }
    }

    public void withdraw(double amount, String ssn) 
            throws InsufficientBalanceException, SsnNotValidException, InsufficientAmountException {
        
        try {
            if (amount <= 0) {
                throw new InsufficientAmountException(amount);
            }

            if (amount > balance) {
                throw new InsufficientBalanceException(getBalance(), amount);
            }

            if (!isSsnValid(ssn)) {
                throw new SsnNotValidException(ssn);
            }

            balance -= amount;

        } catch (InsufficientAmountException | InsufficientBalanceException | SsnNotValidException e) {
            System.err.println("Error: Withdrawal");
            throw e;
        }
    }
}