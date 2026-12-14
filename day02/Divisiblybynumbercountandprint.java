package day02;

import java.util.Scanner;
public class Divisiblybynumbercountandprint {
    public static void main(String[] args) {
        
    
    Scanner in = new Scanner(System.in);
    System.out.print("Enter the number: ");
    int a = in.nextInt();
    System.out.print("Enter the number to divide: ");
    int b = in.nextInt();
    int count = 0;
    for(int i=1;i<=a;i++){
        if(i%b==0){
            System.out.print(i+" ");
            count++;
        }
    }
    System.out.print("\nThe count of numbers divisibly by "+b+" are "+count);
    in.close();
    }
}
