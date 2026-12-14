package day04;

import java.util.Scanner;
public class Voidmethod {
    static void printsum(int a,int b){
        System.out.print("Sum = "+(a+b));

    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int a = in.nextInt();
        int b = in.nextInt();
        printsum(a,b);
        in.close();
    }
}
