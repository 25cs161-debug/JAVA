package day14;

import java.util.Scanner;

class HotelRoom {
    int roomNo;
    String type;
    double price;
    boolean booked;

    static int[] bookedRooms = new int[100];
    static int count = 0;

    HotelRoom(int roomNo, String type) {
        this.roomNo = roomNo;
        this.type = type;
        booked = false;

        if (type.equalsIgnoreCase("Standard")) {
            price = 1500;
        } else if (type.equalsIgnoreCase("Deluxe")) {
            price = 3000;
        } else if (type.equalsIgnoreCase("Suite")) {
            price = 5000;
        }
    }

    void book(int nights) {
        for (int i = 0; i < count; i++) {
            if (bookedRooms[i] == roomNo) {
                System.out.println("Room Already Booked");
                return;
            }
        }

        if (nights <= 0 || price == 0) {
            System.out.println("Invalid Booking");
            return;
        }

        booked = true;
        bookedRooms[count++] = roomNo;

        double subtotal = price * nights;
        double discount = 0;

        if (nights >= 7) {
            discount = subtotal * 0.20;
        } else if (nights >= 3) {
            discount = subtotal * 0.10;
        }

        double afterDiscount = subtotal - discount;
        double gst = afterDiscount * 0.12;
        double finalBill = afterDiscount + gst;

        System.out.println("Booking Successful");
        System.out.println("Subtotal: " + (int) subtotal);
        System.out.println("Discount: " + (int) discount);
        System.out.println("GST: " + (int) gst);
        System.out.println("Final Bill: " + (int) finalBill);
    }
}

public class Hotelroom {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int roomNo = sc.nextInt();
        String type = sc.next();

        HotelRoom room = new HotelRoom(roomNo, type);

        String operation = sc.next();
        int nights = sc.nextInt();

        if (operation.equalsIgnoreCase("Book")) {
            room.book(nights);
        }
        sc.close();
    }
}
