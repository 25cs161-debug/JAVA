package day02;

import java.util.Scanner;
public class Largestofthree {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int first = in.nextInt();
        System.out.print("Enter second number: ");
        int second = in.nextInt();
        System.out.print("Enter third number: ");
        int third = in.nextInt();
        if(first>second && first>third){
            System.out.print(first+" is largest");
        }
        else if(second>first && second>third){
            System.out.print(second+" is largest");
        }
        else if(third>first && third>second){
            System.out.print(third+" is largest");
        }
        else{
            System.out.print(first+" "+second+" and "+third+" are equal");
        }
        in.close();
        
    }
    
}
