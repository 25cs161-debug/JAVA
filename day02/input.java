package day02;

import java.util.Scanner;
public class input {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        int a = in.nextInt();
        System.out.println("You entered: "+a);
        in.close();
    }  
}
