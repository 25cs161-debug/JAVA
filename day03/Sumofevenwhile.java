package day03;

import java.util.Scanner;
public class Sumofevenwhile {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = in.nextInt();
        int temp = num;
        int sumofeven = 0;
        if(num<0){
            System.out.print("Enter valid number");
        }
        while(num>0){
            int last = num%10;
            if(last%2==0){
                sumofeven+=last;
            }
            num=num/10;
        }
        System.out.print("The sum of even digits of the number "+temp+" is "+sumofeven);
        in.close();

    }
    
}
