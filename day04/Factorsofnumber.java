package day04;

import java.util.Scanner;
public class Factorsofnumber {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int a = in.nextInt();
        int b = in.nextInt();
        for(int i = a;i<=b;i++){
            System.out.print("The factors of "+i+" are: ");
            for(int j=1;j<=i;j++){
                if(i%j==0){
                   System.out.print(j+" ");
                }
            }
            System.out.println();
        }
        in.close();
    }
    
}
        