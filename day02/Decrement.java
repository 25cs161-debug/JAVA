package day02;

import java.util.Scanner;
public class Decrement {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter number: ");
        int a = in.nextInt();
        for(int i=a;i>=1;i--){
            System.out.print(i+" " );
        }
        System.out.print("End");
        in.close();
    }
    
}
