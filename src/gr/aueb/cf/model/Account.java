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
        // Initialize the iban and balance attributes
        this.iban = iban;
        this.balance = initialBalance;
        // holder is already initialized
    }

    // Getter for holder
    public User getHolder() {
        return holder;
    }

    // Setter for holder
    public void setHolder(User newHolder) {
        this.holder = newHolder;
    }

    // Getter for iban
    public String getIban() {
        return iban;
    }

    // Setter for iban
    public void setIban(String newIban) {
        this.iban = newIban;
    }

    // Getter for balance
    public double getBalance() {
        return balance;
    }

    // Setter for balance
    public void setBalance(double newBalance) {
        this.balance = newBalance;
    }

    // Method to deposit money into the account
    public void deposit(double amount) {
        // Increase the balance by the deposit amount
        this.balance += amount;
    }

    // Method to withdraw money from the account
    public void withdraw(double amount) {
        // Check if sufficient funds are available
        if (balance >= amount) {
            // Decrease the balance by the withdrawal amount
            this.balance -= amount;
        } else {
            // Handle insufficient funds (throw exception or return error message)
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

    public double getBalance() {
        return balance;
    }

    public class User {
        // Attributes and methods for User class go here
    }

    public class ClassContainingGetHolder {
        private User holder;

        public User getHolder() {
            return holder;
        }

        public ClassContainingGetHolder(User holder) {
            this.holder = holder;
        }
    }

    public class Account {
        private String iban; // Class-level variable to hold the International Bank Account Number

        public String getIban() {
            return iban; // Return the value of the iban variable
        }
    }

    protected boolean isSsnValid(String ssn) {
        if (ssn == null || holder.getSsn() == null) {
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

    public String toString() {
        String result = "Account{";
        
        if (holder != null) {
            result += "holder=" + holder.toString();
        } else {
            result += "holder=null";
        }
        
        result += ", iban='" + iban + "'";
        result += ", balance=" + balance;
        
        result += "}";
        
        return result;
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