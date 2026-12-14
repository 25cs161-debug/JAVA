package day02;
import java.util.Scanner;
public class Calculatorusingswitch {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int first = in.nextInt();
        System.out.print("Enter second number: ");
        int second = in.nextInt();
        System.out.print("Enter the operator: ");
        char operator = in.next().charAt(0);     
       switch(operator){
            case '+':
            System.out.print("Result: "+(first+second));
            break;
            case '-':
            System.out.print("Result: "+(first-second));
            break;
            case '*':
            System.out.print("Result: "+(first*second));
            break;
            case '/':
            if(second!=0){
            System.out.print("Result: "+(first/second));
            }
            else{
                System.out.print("Divisible by zero is not possible");
            }
            break;
            default:
            System.out.print("Enter a valid operator");
            break;           
        }
        in.close();
    }
    
}
