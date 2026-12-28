package day14;

import java.util.Scanner;

class Invoice {
    int invoiceNo;
    String customerName;
    double price;
    int quantity;
    double discount;

    Invoice(int invoiceNo) {
        this(invoiceNo, "Unknown");
    }

    Invoice(int invoiceNo, String customerName) {
        this(invoiceNo, customerName, 0, 0, 0);
    }

    Invoice(int invoiceNo, String customerName,
            double price, int quantity, double discount) {
        this.invoiceNo = invoiceNo;
        this.customerName = customerName;
        this.price = price;
        this.quantity = quantity;
        this.discount = discount;
    }

    void calculate() {
        double subtotal = price * quantity;
        double discountAmount = subtotal * discount / 100;
        double afterDiscount = subtotal - discountAmount;
        double gst = afterDiscount * 0.18;
        double finalAmount = afterDiscount + gst;

        System.out.println("Subtotal: " + (int) subtotal);
        System.out.println("Discount: " + (int) discountAmount);
        System.out.println("GST: " + (int) gst);
        System.out.println("Final Amount: " + (int) finalAmount);
    }
}

public class Shoppinginvoice {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int no = sc.nextInt();
        String name = sc.next();
        double price = sc.nextDouble();
        int quantity = sc.nextInt();
        double discount = sc.nextDouble();

        Invoice i = new Invoice(no, name, price, quantity, discount);
        i.calculate();
        sc.close();
    }
}
