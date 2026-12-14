package day02;

import java.util.Scanner;
public class Passmarkchecker {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter your marks: ");
        float marks = in.nextFloat();
        if(marks>=35 && marks<=100){
            System.out.println(marks+" is a pass mark");
        }
        else if(marks>=0 && marks<35){
            System.out.println(marks+" is fail mark");
        }
        else{
            System.out.println(marks+" is an invalid mark");
        }
        in.close();
    }
    
}
