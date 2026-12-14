package day07;
import java.util.Scanner;
public class Palindromerecursion {
    public static void main(Stringtopic[] args) {
        Scanner in = new Scanner(System.in);
        int a = in.nextInt();
        int result=palindrome(a,0);
        if(result==a){
        System.out.print("Palindrome");
        }
        else{
            System.out.print("Not palindrome");

        }
        in.close();
    }
    static int palindrome(int n,int rev){
        if(n==0){
            return rev;
        }
        int last = n%10;
        rev = rev*10+last;
        return palindrome(n/10,rev);
           

        
    }
    
}
