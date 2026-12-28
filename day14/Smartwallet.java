package day14;

import java.util.Scanner;

class DigitalWallet {
    int walletId;
    String owner;
    double balance;

    DigitalWallet(int walletId, String owner, double balance) {
        this.walletId = walletId;
        this.owner = owner;
        this.balance = balance;
    }

    void addMoney(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Money Added");
        }
    }

    void pay(double amount) {
        if (amount <= 0 || amount > balance) {
            System.out.println("Payment Failed");
            return;
        }

        balance -= amount;

        double cashback = 0;

        if (amount >= 5000) {
            cashback = Math.min(amount * 0.10, 500);
        } else if (amount >= 1000) {
            cashback = amount * 0.05;
        } else if (amount >= 500) {
            cashback = amount * 0.02;
        }

        balance += cashback;

        System.out.println("Payment Successful");
        System.out.println("Cashback: " + (int) cashback);
        System.out.println("Remaining Balance: " + (int) balance);
    }

    boolean transfer(DigitalWallet receiver, double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            receiver.balance += amount;
            return true;
        }

        return false;
    }
}

public class Smartwallet {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        DigitalWallet w = new DigitalWallet(
                sc.nextInt(), sc.next(), sc.nextDouble());

        String operation = sc.next();
        double amount = sc.nextDouble();

        if (operation.equalsIgnoreCase("Pay")) {
            w.pay(amount);
        } else if (operation.equalsIgnoreCase("Add")) {
            w.addMoney(amount);
        }
        sc.close();
    }
}
