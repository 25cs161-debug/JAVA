package day02;

import java.util.Scanner;
public class Alphabetordigit {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter a character: ");
        char ch = in.next().charAt(0);
        if((ch>='a' && ch<='z') || (ch>='A' && ch<='Z')){
            System.out.print(ch+" is an alphabet");
        }
        else if(ch>= '0' && ch <='9'){
            System.out.print(ch+" is a number");
        }
        else{
            System.out.print(ch+" is a special character");
        }
        in.close();
        
    }
    
}
