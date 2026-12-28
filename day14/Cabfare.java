package day14;

import java.util.Scanner;

class CabRide {
    String name;
    double distance;
    String type;
    int waiting;

    CabRide(double distance) {
        this("", distance, "Normal", 0);
    }

    CabRide(double distance, String type) {
        this("", distance, type, 0);
    }

    CabRide(double distance, String type, int waiting) {
        this("", distance, type, waiting);
    }

    CabRide(String name, double distance, String type, int waiting) {
        this.name = name;
        this.distance = distance;
        this.type = type;
        this.waiting = waiting;
    }

    void calculate() {
        double charge = 0;

        if (distance <= 5) {
            charge = distance * 10;
        } else if (distance <= 15) {
            charge = 50 + (distance - 5) * 15;
        } else {
            charge = 50 + 150 + (distance - 15) * 20;
        }

        double base = 50;
        double waitingCharge = waiting * 2;
        double total = base + charge + waitingCharge;

        double premium = 0;

        if (type.equalsIgnoreCase("Premium")) {
            premium = total * 0.20;
        }

        total += premium;

        System.out.println("Base Fare: " + (int) base);
        System.out.println("Distance Charge: " + (int) charge);
        System.out.println("Waiting Charge: " + (int) waitingCharge);
        System.out.println("Premium Charge: " + (int) premium);
        System.out.println("Total Fare: " + (int) total);
    }
}

public class Cabfare {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String name = sc.next();
        double distance = sc.nextDouble();
        String type = sc.next();
        int waiting = sc.nextInt();

        CabRide c = new CabRide(name, distance, type, waiting);
        c.calculate();
        sc.close();
    }
}