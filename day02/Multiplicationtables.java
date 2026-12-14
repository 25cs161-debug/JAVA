package day02;
import java.util.Scanner;
public class Multiplicationtables {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter the number for multiplication table: ");
        int a = in.nextInt();
        System.out.print("Enter the number upto while the table should go: ");
        int b = in.nextInt();
        for(int i=1;i<=b;i++){
            System.out.println(i+" x "+a+" = "+(a*i));
        }
        in.close();
    }
    
}
