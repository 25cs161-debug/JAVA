package day02;

import java.util.Scanner;
public class Evenorodd {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int num = in.nextInt();
        if(num%2==0){
            System.out.print(num+" is even");
        }
        else{
            System.out.print(num+" is odd");
        }
        in.close();
    }
    
}
                                                                     