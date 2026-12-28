package day14;

import java.util.Scanner;

class BankAccount {
    int accountNo;
    String name;
    double balance;

    BankAccount(int accountNo, String name, double balance) {
        this.accountNo = accountNo;
        this.name = name;
        this.balance = balance;
    }

    void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    boolean withdraw(double amount) {
        if (amount > 0 && balance - amount >= 1000) {
            balance -= amount;
            return true;
        }
        return false;
    }

    boolean transfer(BankAccount receiver, double amount) {
        if (amount > 0 && balance - amount >= 1000) {
            balance -= amount;
            receiver.balance += amount;
            return true;
        }
        return false;
    }
}

public class Banktransfer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        BankAccount a1 = new BankAccount(
                sc.nextInt(), sc.next(), sc.nextDouble());

        BankAccount a2 = new BankAccount(
                sc.nextInt(), sc.next(), sc.nextDouble());

        String operation = sc.next();
        int from = sc.nextInt();
        int to = sc.nextInt();
        double amount = sc.nextDouble();

        if (operation.equalsIgnoreCase("Transfer")
                && from == a1.accountNo && to == a2.accountNo) {

            if (a1.transfer(a2, amount)) {
                System.out.println("Transfer Successful");
            } else {
                System.out.println("Transfer Failed");
            }
        }

        System.out.println(a1.name + " Balance: " + (int) a1.balance);
        System.out.println(a2.name + " Balance: " + (int) a2.balance);
        sc.close();
    }
}
