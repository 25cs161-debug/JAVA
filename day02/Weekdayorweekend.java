package day02;

import java.util.Scanner;
public class Weekdayorweekend {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter day: ");
        int day = in.nextInt();
        if(day>=1 && day<=5){
            System.out.print("Weekday");
        }
        else if(day==6 || day ==7){
            System.out.print("Weekend");
        }
        else{
            System.out.print("Invalid");
        }
        in.close();
    }

    
}     
