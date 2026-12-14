package day02;

import java.util.Scanner;
public class Sumofeven {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter the range: ");
        int a = in.nextInt();
        int evensum=0;
        for(int i=2;i<=a;i+=2){
            evensum+=i;
        }
        System.out.print("The sum of even numbers from "+2+" to "+a+" is "+evensum);
        in.close();
    }
}
