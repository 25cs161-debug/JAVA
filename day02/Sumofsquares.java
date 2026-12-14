package day02;
import java.util.Scanner;
public class Sumofsquares {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int a = in.nextInt();
        int sumofsquares = 0;
        for(int i=1;i<=a;i++){
            sumofsquares+=i*i;
        }
        System.out.println("The sum of squares of numbers from 1 to "+a+" is "+sumofsquares);
        in.close();
        
    }
    
}
