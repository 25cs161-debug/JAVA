package day14;

import java.util.Scanner;

class Product {
    int id;
    String name;
    double purchasePrice;
    double sellingPrice;
    int stock;
    double profit = 0;

    Product(int id, String name, double purchasePrice,
            double sellingPrice, int stock) {
        this.id = id;
        this.name = name;
        this.purchasePrice = purchasePrice;
        this.sellingPrice = sellingPrice;
        this.stock = stock;
    }

    void sell(int quantity) {
        if (quantity <= 0 || quantity > stock) {
            System.out.println("Insufficient Stock");
        } else {
            stock -= quantity;
            profit += (sellingPrice - purchasePrice) * quantity;
            System.out.println("Sale Successful");
        }
    }

    void addStock(int quantity) {
        if (quantity > 0) {
            stock += quantity;
            System.out.println("Stock Added");
        }
    }
}

public class Inventorymanagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Product p = new Product(
                sc.nextInt(),
                sc.next(),
                sc.nextDouble(),
                sc.nextDouble(),
                sc.nextInt()
        );

        for (int i = 0; i < 4; i++) {
            String operation = sc.next();

            if (operation.equalsIgnoreCase("Sell")) {
                int quantity = sc.nextInt();
                p.sell(quantity);
            } else if (operation.equalsIgnoreCase("Add")) {
                int quantity = sc.nextInt();
                p.addStock(quantity);
            }
        }

        System.out.println("Remaining Stock: " + p.stock);
        System.out.println("Total Profit: " + (int) p.profit);
        sc.close();
    }
}
