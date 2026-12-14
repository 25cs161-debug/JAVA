package day03;

import java.util.Scanner;
public class Palindrome {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter the number: ");
        long num = in.nextLong();
        long temp = num;
        long reverse = 0;
        while(num>0){
            long last = num%10;
            reverse = (reverse*10)+last;
            num/=10;
        }
        System.out.print(reverse);
        if(temp==reverse){
            System.out.print(" is Palindrome");
        }
        else{
            System.out.print(" is not a palindrome");
        }
        
        in.close();
    }
    
}