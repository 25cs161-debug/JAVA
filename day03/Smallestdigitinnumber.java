package day03;

import java.util.Scanner;
public class Smallestdigitinnumber {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int num = in.nextInt();
        int min = 9;
        while(num>0){
            int last = num%10;
            if(last<min){
                min=last;
            }
            num/=10;
        }
        System.out.print(min);
        in.close();
    }
    
}
