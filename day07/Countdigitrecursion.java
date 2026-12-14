package day07;

import java.util.Scanner;
public class Countdigitrecursion {
    public static void main(Stringtopic[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter the number to find the count");
        long num = in.nextInt();
        long result = count(num);
        System.out.print(result);
        in.close();

    }
    static long count(long n){
        if(n==0){
            return 0;
        }
       long rem = n/10;
       return 1+count(rem);
    
}
}
