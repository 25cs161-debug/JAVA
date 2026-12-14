package day04;

import java.util.Scanner;
public class Tableusingdowhile {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int a = in.nextInt();
        int b = in.nextInt();
        int i=1;
        do{
            System.out.println(a+" x "+i+" = "+(a*i));
            i++;
        }
        while(i<=b);
        in.close();

    }
    
}
