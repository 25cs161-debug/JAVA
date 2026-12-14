package day02;

import java.util.Scanner;
public class Stringinput {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter your first name: ");
        String name = in.next();
        in.nextLine(); //if this is not provided the full name input we cant get it will be skipped
        System.out.print("Enter your full name: ");
        String fullname = in.nextLine();
        System.out.println("First: "+name);
        System.out.println("Full: "+fullname);
        in.close();
    }
    
}
