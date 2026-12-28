package day14;

import java.util.Scanner;

public class Electricity {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int consumerNo = sc.nextInt();
        String name = sc.next();
        int units = sc.nextInt();

        double bill = 0;

        if (units <= 100) {
            bill = units * 2;
        } else if (units <= 200) {
            bill = 100 * 2 + (units - 100) * 3;
        } else if (units <= 400) {
            bill = 100 * 2 + 100 * 3 + (units - 200) * 5;
        } else {
            bill = 100 * 2 + 100 * 3 + 200 * 5
                    + (units - 400) * 7;
        }

        System.out.println("Consumer Number: " + consumerNo);
        System.out.println("Consumer Name: " + name);
        System.out.println("Total Bill: " + (int) bill);
        sc.close();
    }
}
