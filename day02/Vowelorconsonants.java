package day02;

import java.util.Scanner;
public class Vowelorconsonants {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter an alphabet: ");
        char ch = in.next().charAt(0); //if 0 is not given it will take the second letter in the character
        if(ch>='A'&& ch<='Z' || ch>='a' && ch<='z'){
            if(ch=='a' || ch=='e'|| ch=='i' || ch=='o'||ch=='u' ||ch=='A' || ch=='E'|| ch=='I' || ch=='O'||ch=='U'){
                System.out.println(ch+" is a vowel");
            }
            else{
                System.out.println(ch+" is a consonant");
            }
        }
        else{
            System.out.println("Enter a valid alphabet");
        }
        in.close();
    }
    
}
