package day02;

import java.util.Scanner;
public class Leapyear {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter year: ");
        int year = in.nextInt();
        if(year%4==0 && year%400==0){
            System.out.print(year+" is leap year");
        }
        else{
            System.out.print(year+" is not a leap year");
        }
        in.close();
    }
    
}
