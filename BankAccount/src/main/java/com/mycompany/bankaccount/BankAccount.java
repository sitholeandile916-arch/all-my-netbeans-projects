
package com.mycompany.bankaccount;

// Parent Class (No 'public' keyword)
class BankAccount {
    private String accountNumber;
    private double balance;

    public BankAccount(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
        } else {
            System.out.println("Insufficient balance");
        }
    }

    public double getBalance() {
        return balance;
    }
}

// Child Class (No 'public' keyword)
class SavingsAccount extends BankAccount {

    public SavingsAccount(String accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    public void withdraw(double amount) {
        if (getBalance() - amount < 100) {
            System.out.println("Minimum balance of $100 required!");
        } else {
            super.withdraw(amount);
        }
    }
}

// Main Class matching the file name (Public)
public class Main {
    public static void main(String[] args) {
        // Part A - Test the BankAccount class
        System.out.println("--- Part A: Testing BankAccount ---");
        BankAccount ba = new BankAccount("BA1234", 500.0);
        
        ba.deposit(1000.0);
        System.out.println("Balance after $1000 deposit: $" + ba.getBalance());
        
        ba.withdraw(600.0);
        System.out.println("Balance after $600 withdrawal: $" + ba.getBalance());
        System.out.println();

        // Part B - Test the SavingsAccount class (Allowed Withdrawal)
        System.out.println("--- Part B: Testing SavingsAccount (Allowed Withdrawal) ---");
        SavingsAccount sa1 = new SavingsAccount("SA1234", 450.0);
        
        sa1.withdraw(300.0);
        System.out.println("Balance after withdrawal attempt: $" + sa1.getBalance());
        System.out.println();

        // Part C - Test the minimum balance restriction (Denied Withdrawal)
        System.out.println("--- Part C: Testing SavingsAccount (Minimum Balance Restriction) ---");
        SavingsAccount sa2 = new SavingsAccount("SA1000", 300.0);
        
        sa2.withdraw(250.0);
        System.out.println("Balance after withdrawal attempt: $" + sa2.getBalance());
    }
}
