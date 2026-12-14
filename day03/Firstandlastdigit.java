package day03;

import java.util.Scanner;
public class Firstandlastdigit {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter the number: ");
        long num = in.nextLong();
        long first = 0;
        long last = num%10 ;
        long l =0;
        if(num==0){
          first=0;
          last=0;
        }

        while(num>0){
            l = num%10;
            num/=10;
        }
        first = l;
        System.out.println("First digit: "+first);
        System.out.println("Last digit: "+last);
        in.close();
    }
    
}
