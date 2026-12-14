package day04;

import java.util.Scanner;
public class Dowhileloop {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int a = in.nextInt();
        do{
            System.out.print(a+" ");
            a--;
        }
        while(a>0);
        in.close();
    }
    
}
