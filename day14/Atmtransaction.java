package day14;

import java.util.Scanner;

class ATMAccount {
    int accountNo;
    int pin;
    double balance;
    int attempts = 0;
    boolean verified = false;
    boolean locked = false;

    ATMAccount(int accountNo, int pin, double balance) {
        this.accountNo = accountNo;
        this.pin = pin;
        this.balance = balance;
    }

    void verifyPin(int enteredPin) {
        if (locked) {
            System.out.println("Account Locked");
            return;
        }

        if (enteredPin == pin) {
            verified = true;
            System.out.println("PIN Verified");
        } else {
            attempts++;

            if (attempts >= 3) {
                locked = true;
                System.out.println("Account Locked");
            } else {
                System.out.println("Incorrect PIN");
            }
        }
    }

    void checkBalance() {
        if (verified && !locked) {
            System.out.println("Current Balance: " + (int) balance);
        }
    }

    void deposit(double amount) {
        if (!verified || locked) {
            return;
        }

        if (amount > 0) {
            balance += amount;
            System.out.println("Deposit Successful");
        }
    }

    void withdraw(double amount) {
        if (!verified || locked) {
            return;
        }

        if (amount > 0 && amount % 100 == 0
                && amount <= 20000 && balance - amount >= 500) {
            balance -= amount;
            System.out.println("Withdrawal Successful");
        } else {
            System.out.println("Withdrawal Failed");
        }
    }

    boolean transfer(ATMAccount receiver, double amount) {
        if (verified && !locked && amount > 0
                && balance - amount >= 500) {
            balance -= amount;
            receiver.balance += amount;
            return true;
        }

        return false;
    }
}

public class Atmtransaction {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        sc.next();
        int accountNo = sc.nextInt();

        sc.next();
        int pin = sc.nextInt();

        sc.next();
        double balance = sc.nextDouble();

        ATMAccount account = new ATMAccount(accountNo, pin, balance);

        for (int i = 0; i < 3; i++) {
            if (!sc.hasNext()) {
                break;
            }

            String operation = sc.next();

            if (operation.equalsIgnoreCase("Verify")) {
                account.verifyPin(sc.nextInt());
            } else if (operation.equalsIgnoreCase("Withdraw")) {
                account.withdraw(sc.nextDouble());
            } else if (operation.equalsIgnoreCase("Deposit")) {
                account.deposit(sc.nextDouble());
            } else if (operation.equalsIgnoreCase("Check")) {
                account.checkBalance();
            }
        }

        if (account.verified && !account.locked) {
            System.out.println("Current Balance: " + (int) account.balance);
        }
        sc.close();
    }
}
