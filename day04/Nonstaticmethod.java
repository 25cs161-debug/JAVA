package day04;

import java.util.Scanner;
public class Nonstaticmethod {
    int add(int a,int b){
        return a+b;
    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int a = in.nextInt();
        int b = in.nextInt();
        Nonstaticmethod obj = new Nonstaticmethod();
        System.out.print("The sum is: "+obj.add(a,b));
        in.close();
    }
    
}
