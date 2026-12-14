package day03;

import java.util.Scanner;
public class Digitfrequency {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter the number: ");
        long num = in.nextLong();
        long temp = num;
        System.out.print("Enter the target to find frequency: ");
        int target = in.nextInt();
        int count = 0;
        if(num<0){
            System.out.print("Enter valid number");
        }
        if(num==0){
            System.out.println("The entered number is zero");
        }

        while(num>0){
              long last = num%10;
              if(last==target){
                count++;
              }
              num/=10;
        }
        System.out.print("The no of "+target+" in the "+temp+" is "+count);
        in.close();
    }
    
}