package day02;

import java.util.Scanner;
public class Sumofnumbers {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int sum =0;
        System.out.print("Enter the range of number: ");
        int num = in.nextInt();
        for(int i=1;i<=num;i++){
            sum+=i;
        }
        System.out.print("The sum of numbers from 1 to 100 is "+sum);
        in.close();
    }
    
}
