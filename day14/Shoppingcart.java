package day14;

import java.util.Scanner;

class ShoppingCart {
    String name;
    double price;
    int quantity;

    ShoppingCart(String name, double price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    double getAmount() {
        return price * quantity;
    }
}

public class Shoppingcart {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ShoppingCart p1 = new ShoppingCart(
            sc.next(), sc.nextDouble(), sc.nextInt()
        );

        ShoppingCart p2 = new ShoppingCart(
            sc.next(), sc.nextDouble(), sc.nextInt()
        );

        ShoppingCart p3 = new ShoppingCart(
            sc.next(), sc.nextDouble(), sc.nextInt()
        );

        double total = p1.getAmount() + p2.getAmount() + p3.getAmount();

        double discount = 0;

        if (total >= 5000) {
            discount = total * 0.15;
        } else if (total >= 3000) {
            discount = total * 0.10;
        } else if (total >= 1000) {
            discount = total * 0.05;
        }

        System.out.println("Total Purchase: " + (int) total);
        System.out.println("Discount: " + (int) discount);
        System.out.println("Final Amount: " + (int) (total - discount));
        sc.close();
    }
}
