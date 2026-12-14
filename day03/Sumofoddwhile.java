package day03;

import java.util.Scanner;
public class Sumofoddwhile {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = in.nextInt();
        int temp = num;
        int sumofodd = 0;
        if(num<0){
            System.out.print("Enter valid number");
        }
        while(num>0){
            int last = num%10;
            if(last%2!=0){
                sumofodd+=last;
            }
            num=num/10;
        }
        System.out.print("The sum of odd digits of the number "+temp+" is "+sumofodd);
        in.close();

    }
    
}
