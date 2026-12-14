package day02;

import java.util.Scanner;
public class Grade {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter your marks: ");
        int mark = in.nextInt();
        if(mark<0 || mark>100){
            System.out.print("Invalid mark");
        }
        else if(mark>=90){
            System.out.print("Grade A");
        }
        else if(mark>=80){
            System.out.print("Grade B");
        }
        else if(mark>=70){
            System.out.print("Grade C");
        }
        else if(mark>=60){
            System.out.print("Grade D");
        }
        else if(mark>=35){
            System.out.print("Grade E");
        }
        else{
            System.out.print("Fail");
        }
        in.close();
    }
    
}
