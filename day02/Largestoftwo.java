package day02;

import java.util.Scanner;
public class Largestoftwo {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int first = in.nextInt();
        System.out.print("Enter second number: ");
        int second = in.nextInt();
        if(first>second){
            System.out.print(first+" is largest");
        }
        else if(second>first){
            System.out.print(second+" is largest");
        }
        else{
            System.out.print(first+" "+second+" are equal");
        }
        in.close();
    }
}
