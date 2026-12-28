package day14;

import java.util.Scanner;

class Laptop {
    String brand;
    int ram;
    int storage;
    double price;

    Laptop() {
        brand = "Unknown";
        ram = 0;
        storage = 0;
        price = 1;
    }

    Laptop(String brand, int ram, int storage, double price) {
        this.brand = brand;
        this.ram = ram;
        this.storage = storage;
        this.price = price;
    }

    Laptop(Laptop l) {
        this.brand = l.brand;
        this.ram = l.ram;
        this.storage = l.storage;
        this.price = l.price;
    }

    double getScore() {
        return (ram * 1000.0 + storage) / price;
    }
}

public class Objectcomp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Laptop l1 = new Laptop(
                sc.next(), sc.nextInt(), sc.nextInt(), sc.nextDouble());

        Laptop l2 = new Laptop(
                sc.next(), sc.nextInt(), sc.nextInt(), sc.nextDouble());

        Laptop l3 = new Laptop(l1);

        System.out.println(l1.brand + " Value Score: " + l1.getScore());
        System.out.println(l2.brand + " Value Score: " + l2.getScore());
        System.out.println(l3.brand);

        if (l1.getScore() > l2.getScore()) {
            System.out.println("Better Value: " + l1.brand);
        } else if (l2.getScore() > l1.getScore()) {
            System.out.println("Better Value: " + l2.brand);
        } else if (l1.price < l2.price) {
            System.out.println("Better Value: " + l1.brand);
        } else {
            System.out.println("Better Value: " + l2.brand);
        }
        sc.close();
    }
}
