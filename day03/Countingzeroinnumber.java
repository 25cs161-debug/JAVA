package day03;

import java.util.Scanner;
public class Countingzeroinnumber {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int num = in.nextInt();
        int temp = num;
        int count = 0;
        if(num<0){
            System.out.print("Enter a valid number");
        }
        else if(num==0){
          count++;
        }
        else{
        while(num>0){
            int last =  num%10;
            if(last==0){
            count++;
            }
            num/=10;

        }
    }
        System.out.print("The no of zeros in the digit "+temp+" is " +count);
        in.close();
    }
    
}               
