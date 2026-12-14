package day04;
import java.util.Scanner;
public class Oddcentertriangle {
     public static void main(String[] args) {
         Scanner in = new Scanner(System.in);
        int a = in.nextInt();

        for (int i = 1; i <= a; i++) {
            for (int j = 1; j <= a - i; j++) {
                System.out.print("  ");
            }
            for (int k = 1; k <= 2*i-1; k++) {
                System.out.print("* ");
            }
            System.out.println();
        }

        in.close();
    
}
}
