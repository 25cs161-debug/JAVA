package day04;

import java.util.Scanner;
public class Sumofnnumbers {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int a = in.nextInt();
        int sum=0;
        do{
            sum=sum+a;
            a--;
        }
        while(a>0);
        System.out.print(sum);
        in.close();
    }
    
}
