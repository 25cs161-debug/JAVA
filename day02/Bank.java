package day02;
import java.util.Scanner;
public class Bank {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int pin = 3456, balance = 10000;
        System.out.print("Enter pin: ");
        int userpin= in.nextInt();
        if(pin==userpin){
            System.out.print("Enter amt to withdraw: ");
                int amt = in.nextInt();
                if(amt<=balance){
                    if(amt%100==0){
                    System.out.println("Collect amount: "+amt);
                    System.out.print("Do you want to check the balance: y or n: ");
                    char ch = in.next().charAt(0);
                    if(ch=='y')
                    {
                    int remaining = balance-amt;
                    System.out.print("The remaining balance is: "+remaining);
                    }
                }
            }
                else{
                    System.out.print("Insufficient balance");
                }           
            }
        else{
            System.out.print("Wrong PIN");
        }
        in.close();
    }
}