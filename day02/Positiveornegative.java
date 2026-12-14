package day02;

import java.util.Scanner;
public class Positiveornegative {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter numbers: ");
        int num = in.nextInt();
        if(num>0){
            System.out.println(num+" is positive");
        }
        else if(num<0){
            System.out.println(num+" is negative");
        }
        else{
            System.out.println(num+" is zero");
        }
        in.close();
    }
    
}
