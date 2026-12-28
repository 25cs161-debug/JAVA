package day14;

import java.util.Scanner;

class TrainTicket {
    String name;
    int age;
    double distance;
    String travelClass;

    TrainTicket(String name, int age, double distance) {
        this(name, age, distance, "Sleeper");
    }

    TrainTicket(String name, int age, double distance, String travelClass) {
        this.name = name;
        this.age = age;
        this.distance = distance;
        this.travelClass = travelClass;
    }

    void calculate() {
        double rate = 2;

        if (travelClass.equalsIgnoreCase("AC")) {
            rate = 5;
        } else if (travelClass.equalsIgnoreCase("First Class")) {
            rate = 8;
        }

        double original = 100 + distance * rate;
        double discount = 0;

        if (age < 5) {
            discount = original;
        } else if (age <= 12) {
            discount = original * 0.50;
        } else if (age >= 60) {
            discount = original * 0.30;
        }

        double finalFare = original - discount;

        System.out.println("Original Fare: " + (int) original);
        System.out.println("Discount: " + (int) discount);
        System.out.println("Final Fare: " + (int) finalFare);
    }
}

public class Railwayreservation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String name = sc.next();
        int age = sc.nextInt();
        double distance = sc.nextDouble();
        String travelClass = sc.next();

        TrainTicket t = new TrainTicket(name, age, distance, travelClass);
        t.calculate();
        sc.close();
    }
}