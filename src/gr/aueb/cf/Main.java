package gr.aueb.cf;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

public class Main {

    // Main Method
    public static void main(String[] args) {
        // Functionality Implementation
        // Print output to the console
        System.out.println("Hello, World!");

        // Perform calculations or data manipulations
        // Example: Calculate sum of two numbers
        int number1 = 5;
        int number2 = 10;
        int sum = number1 + number2;
        System.out.println(sum);

        // Create and use objects from other classes if necessary
        // Example: Create an object of another class
        OtherClass object = new OtherClass();
        object.performAction();

        // Error Handling
        try {
            // Code that may throw an exception
            riskyOperation();
        } catch (Exception e) {
            // Handle the exception
            System.out.println("An error occurred: " + e.getMessage());
        }
    }

    public class User {
        private String firstName;
        private String lastName;
        private String ssn;

        public User(String firstName, String lastName, String ssn) {
            this.firstName = firstName;
            this.lastName = lastName;
            this.ssn = ssn;
        }

        @Override
        public String toString() {
            return String.format("User: %s %s, SSN: %s", firstName, lastName, ssn);
        }
    }

    public class Account {
        private User owner;
        private String accountNumber;
        private double balance;

        public Account(User owner, String accountNumber, double balance) {
            this.owner = owner;
            this.accountNumber = accountNumber;
            this.balance = balance;
        }

        public void deposit(double amount) {
            balance += amount;
        }

        public void withdraw(double amount, String ssn) throws InsufficientAmountException, InsufficientBalanceException, SsnNotValidException {
            if (amount <= 0) {
                throw new InsufficientAmountException("Withdrawal amount must be greater than zero.");
            }
            if (!owner.getSsn().equals(ssn)) {
                throw new SsnNotValidException(ssn);
            }
            if (amount > balance) {
                throw new InsufficientBalanceException("Insufficient balance for withdrawal.");
            }
            balance -= amount;
        }

        @Override
        public String toString() {
            return String.format("Account: %s, Balance: %.2f", accountNumber, balance);
        }
    }

    public class OverdraftAccount extends Account {
        private double overdraftLimit;

        public OverdraftAccount(User owner, String accountNumber, double balance, double overdraftLimit) {
            super(owner, accountNumber, balance);
            this.overdraftLimit = overdraftLimit;
        }

        @Override
        public void withdraw(double amount, String ssn) throws InsufficientAmountException, SsnNotValidException {
            if (amount <= 0) {
                throw new InsufficientAmountException("Withdrawal amount must be greater than zero.");
            }
            if (!owner.getSsn().equals(ssn)) {
                throw new SsnNotValidException(ssn);
            }
            if (amount > (balance + overdraftLimit)) {
                throw new InsufficientBalanceException("Insufficient balance and overdraft limit for withdrawal.");
            }
            balance -= amount;
        }
    }

    public class OverdraftJointAccount extends OverdraftAccount {
        private User jointOwner;

        public OverdraftJointAccount(User owner, String accountNumber, double balance, double overdraftLimit, User jointOwner) {
            super(owner, accountNumber, balance, overdraftLimit);
            this.jointOwner = jointOwner;
        }

        @Override
        public void withdraw(double amount, String ssn) throws InsufficientAmountException, InsufficientBalanceException, SsnNotValidException {
            if (amount <= 0) {
                throw new InsufficientAmountException("Withdrawal amount must be greater than zero.");
            }
            if (!owner.getSsn().equals(ssn) && !jointOwner.getSsn().equals(ssn)) {
                throw new SsnNotValidException(ssn);
            }
            if (amount > (balance + overdraftLimit)) {
                throw new InsufficientBalanceException("Insufficient balance and overdraft limit for withdrawal.");
            }
            balance -= amount;
        }
    }

    public class InsufficientAmountException extends Exception {
        public InsufficientAmountException(String message) {
            super(message);
        }
    }

    public class InsufficientBalanceException extends Exception {
        public InsufficientBalanceException(String message) {
            super(message);
        }
    }

    public class SsnNotValidException extends Exception {
        public SsnNotValidException(String ssn) {
            super(String.format("Ssn %s is not valid", ssn));
        }
    }

    public static void main(String[] args) {
        User john = new User("John", "N.", "2424");
        User michael = new User("Michael", "W.", "1234");

        Account acc = new Account(john, "GR2424", 100);
        OverdraftAccount overJohn = new OverdraftAccount(john, "GR2424", 100, 50);
        OverdraftJointAccount overJointAccount = new OverdraftJointAccount(john, "GR2424", 100, 200, michael);

        try {
            System.out.println("Account: \n" + acc.toString());
            System.out.println("Overdraft: \n" + overJohn.toString());

            overJointAccount.deposit(100);
            overJointAccount.withdraw(50, "2424");
            System.out.println("Overdraft joint account: \n" + overJointAccount.toString());
        } catch (InsufficientAmountException | InsufficientBalanceException | SsnNotValidException e) {
            System.out.println(e.getMessage());
        }
    }
}