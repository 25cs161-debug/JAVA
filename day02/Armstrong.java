package day02;

import java.util.Scanner;
public class Armstrong {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter a number to find armstrong: ");
        int a = in.nextInt();
        int temp = a;
        int arm = 0;

        while(a>0){
          int rem = a%10;
          arm+=rem*rem*rem;
          a=a/10;

        }
        if(temp==arm){
            System.out.print(temp+" is armstrong");
        }
        else{
            System.out.print(temp+"  is not armstrong");
        }
        in.close();
    }
    
}
