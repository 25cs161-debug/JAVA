package day14;

import java.util.Scanner;

class RechargePlan {
    int planId;
    int validity;
    int dailyData;
    int price;

    RechargePlan(int planId) {
        this(planId, 28, 2, 299);
    }

    RechargePlan(int planId, int validity, int price) {
        this(planId, validity, 2, price);
    }

    RechargePlan(int planId, int validity, int dailyData, int price) {
        this.planId = planId;
        this.validity = validity;
        this.dailyData = dailyData;
        this.price = price;
    }

    void display() {
        System.out.println("Plan ID: " + planId);
        System.out.println("Validity: " + validity + " days");
        System.out.println("Total Data: " + (validity * dailyData) + " GB");
        System.out.println("Price: " + price);
    }
}

public class Mobilerecharge {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int id = sc.nextInt();
        int validity = sc.nextInt();
        int data = sc.nextInt();
        int price = sc.nextInt();

        RechargePlan r = new RechargePlan(id, validity, data, price);
        r.display();
        sc.close();
    }
}
