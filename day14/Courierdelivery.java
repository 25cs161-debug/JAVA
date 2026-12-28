package day14;

import java.util.Scanner;

class Courier {
    String sender;
    String receiver;
    int weight;
    int distance;
    String type;

    Courier(String sender, String receiver, int weight,
            int distance, String type) {
        this.sender = sender;
        this.receiver = receiver;
        this.weight = weight;
        this.distance = distance;
        this.type = type;
    }

    void calculate() {
        double weightCharge;

        if (weight <= 1) {
            weightCharge = weight * 50;
        } else if (weight <= 5) {
            weightCharge = 50 + (weight - 1) * 30;
        } else {
            weightCharge = 50 + 4 * 30 + (weight - 5) * 20;
        }

        double distanceCharge = distance * 2;
        double total = weightCharge + distanceCharge;

        double expressCharge = 0;

        if (type.equalsIgnoreCase("Express")) {
            expressCharge = total * 0.30;
        }

        total += expressCharge;

        System.out.println("Weight Charge: " + (int) weightCharge);
        System.out.println("Distance Charge: " + (int) distanceCharge);
        System.out.println("Express Charge: " + (int) expressCharge);
        System.out.println("Total Charge: " + (int) total);
    }
}

public class Courierdelivery {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String sender = sc.next();
        String receiver = sc.next();
        int weight = sc.nextInt();
        int distance = sc.nextInt();
        String type = sc.next();

        Courier c = new Courier(sender, receiver, weight, distance, type);
        c.calculate();
        sc.close();
    }
}