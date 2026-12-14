package day03;

import java.util.Scanner;
public class Strongnumber {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int num = in.nextInt();
        int temp = num;
        int sum=0;
        while(num>0){
            int digit = num%10;
            int fact=1;
            for(int i=digit;i>0;i--){
                fact=fact*i;
            }
            sum=sum+fact;
            num/=10;
        }
        if(temp==sum){
            System.out.print("Strong");
        }
        else{
            System.out.print("Not strong");
        }
        in.close();
    }
    
}
