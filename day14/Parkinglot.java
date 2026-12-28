package day14;

import java.util.Scanner;

class ParkingLot {
    String[] vehicleNo;
    String[] vehicleType;
    int count;
    double revenue;

    ParkingLot(int capacity) {
        vehicleNo = new String[capacity];
        vehicleType = new String[capacity];
        count = 0;
        revenue = 0;
    }

    void park(String number, String type) {
        if (count == vehicleNo.length) {
            System.out.println("Parking Full");
            return;
        }

        for (int i = 0; i < count; i++) {
            if (vehicleNo[i].equals(number)) {
                System.out.println("Vehicle Already Parked");
                return;
            }
        }

        vehicleNo[count] = number;
        vehicleType[count] = type;
        count++;

        System.out.println("Vehicle Parked");
    }

    void exit(String number, int hours) {
        int index = -1;

        for (int i = 0; i < count; i++) {
            if (vehicleNo[i].equals(number)) {
                index = i;
                break;
            }
        }

        if (index == -1 || hours <= 0) {
            System.out.println("Invalid Exit");
            return;
        }

        int rate = 0;

        if (vehicleType[index].equalsIgnoreCase("Bike")) {
            rate = 10;
        } else if (vehicleType[index].equalsIgnoreCase("Car")) {
            rate = 30;
        } else if (vehicleType[index].equalsIgnoreCase("Truck")) {
            rate = 50;
        }

        int charge = rate * hours;
        revenue += charge;

        for (int i = index; i < count - 1; i++) {
            vehicleNo[i] = vehicleNo[i + 1];
            vehicleType[i] = vehicleType[i + 1];
        }

        count--;

        System.out.println("Vehicle Exited");
        System.out.println("Parking Charge: " + charge);
    }

    void display() {
        System.out.println("Available Slots: " + (vehicleNo.length - count));
        System.out.println("Total Revenue: " + (int) revenue);
    }
}

public class Parkinglot {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        sc.next();
        int capacity = sc.nextInt();

        ParkingLot p = new ParkingLot(capacity);

        for (int i = 0; i < 5; i++) {
            String operation = sc.next();

            if (operation.equalsIgnoreCase("Park")) {
                String number = sc.next();
                String type = sc.next();
                p.park(number, type);
            } else if (operation.equalsIgnoreCase("Exit")) {
                String number = sc.next();
                int hours = sc.nextInt();
                p.exit(number, hours);
            }
        }

        p.display();
        sc.close();
    }
}
