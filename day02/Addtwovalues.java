package day02;

import java.util.Scanner;
public class Addtwovalues {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int first = in.nextInt();
        System.out.print("Enter second number: ");
        int second = in.nextInt();
        int sum = first+second;
        System.out.print("The sum of "+first+" and "+second+" is "+sum);
        in.close();
    }
    
}
