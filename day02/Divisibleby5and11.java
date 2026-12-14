package day02;

import java.util.Scanner;
public class Divisibleby5and11 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter number: ");
        int a = in.nextInt();
        if(a%5==0 && a%11==0){
            System.out.print(a+" is divisible by 5 and 11");
        }
        else{
            System.out.print(a+" is not divisible by 5 and 11");
        }
        in.close();
    }
    
}
