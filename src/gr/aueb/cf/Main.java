package gr.aueb.cf;

import jakarta.validation.constraints.NotNull;
import java.util.List;
import java.util.ArrayList;
import java.io.IOException;
import java.math.BigDecimal;

public class Main {

    public static void main(String[] args) {
        // Code execution starts here
        // (Additional functionality can be added here)
        
        // (Output to console can be implemented here)
        
        // (Basic error handling can be implemented here if necessary)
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

        public void withdraw(double amount, String ssn) throws InsufficientBalanceException, SsnNotValidException {
            if (!owner.getSsn().equals(ssn)) {
                throw new SsnNotValidException(ssn);
            }
            if (balance < amount) {
                throw new InsufficientBalanceException("Insufficient balance for withdrawal");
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
            if (!owner.getSsn().equals(ssn)) {
                throw new SsnNotValidException(ssn);
            }
            if (balance + overdraftLimit < amount) {
                throw new InsufficientAmountException("Withdrawal exceeds balance and overdraft limit");
            }
            super.withdraw(amount, ssn);
        }
    }

    public class OverdraftJointAccount extends OverdraftAccount {
        private User jointOwner;

        public OverdraftJointAccount(User owner, String accountNumber, double balance, double overdraftLimit, User jointOwner) {
            super(owner, accountNumber, balance, overdraftLimit);
            this.jointOwner = jointOwner;
        }

        @Override
        public void withdraw(double amount, String ssn) throws InsufficientAmountException, SsnNotValidException {
            if (!owner.getSsn().equals(ssn) && !jointOwner.getSsn().equals(ssn)) {
                throw new SsnNotValidException(ssn);
            }
            if (balance + overdraftLimit < amount) {
                throw new InsufficientAmountException("Withdrawal exceeds combined balance and overdraft limit");
            }
            super.withdraw(amount, ssn);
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
        } catch (InsufficientAmountException e) {
            System.out.println(e.getMessage());
        } catch (InsufficientBalanceException e) {
            System.out.println(e.getMessage());
        } catch (SsnNotValidException e) {
            System.out.println(e.getMessage());
        }
    }
}