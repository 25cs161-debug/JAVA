package day03;

import java.util.Scanner;
public class Happynumber {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int num = in.nextInt();
        int temp = num;
        if(num<0){
            System.out.print("Enter a valid number: ");
        }
        while(temp!=1 && temp!=4){
            int sum = 0;
            while(temp>0)
            {
            int last = temp%10;
            sum=sum+(last*last);
            temp/=10;
            }
            temp = sum;
        }
        if(temp==1){
            System.out.print("Happy number");
        }
        else{
            System.out.print("Not happy number");
        }
        in.close();

    }
    
}
