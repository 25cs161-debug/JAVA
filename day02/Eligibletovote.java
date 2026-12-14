package day02;

import java.util.Scanner;
public class Eligibletovote{
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter age: ");
        int age = in.nextInt();
        if(age>=18){
            System.out.print("Eligible to vote");
        }
        else{
            System.out.print("Not eligible to vote");
        }
        in.close();
    }
}