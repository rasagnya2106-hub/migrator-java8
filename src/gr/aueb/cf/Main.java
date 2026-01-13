package gr.aueb.cf;

import gr.aueb.cf.exceptions.InsufficientAmountException;
import gr.aueb.cf.exceptions.InsufficientBalanceException;
import gr.aueb.cf.exceptions.SsnNotValidException;
import gr.aueb.cf.model.Account;
import gr.aueb.cf.model.OverdraftAccount;
import gr.aueb.cf.model.OverdraftJointAccount;
import gr.aueb.cf.model.User;

public class Main {
    public static void main(String[] args) {
        var john = new User("John", "N.", "2424");
        var michael = new User("Michael", "W. ", "1234");

        var acc = new Account(john, "GR2424", 100);
        var overJohn = new OverdraftAccount(john, "GR2424", 50);
        var overJointAccount = new OverdraftJointAccount(john, "GR2424", 200, michael);
        try {
            System.out.println("Account: \n" + acc);
            System.out.println("Overdraft: \n" + overJohn);

            overJointAccount.deposit(100);
            overJointAccount.withdraw(50, "2424");
            System.out.println("Overdraft joint account: \n" + overJointAccount);
        } catch (InsufficientAmountException | InsufficientBalanceException | SsnNotValidException e){
            System.out.println(e.getMessage());
        }
    }
}