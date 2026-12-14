package day02;

import java.util.Scanner;
public class Studentdetails {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Name: ");
        String name = in.nextLine();
        System.out.print("Age: ");
        int age = in.nextInt();
        in.nextLine();
        System.out.print("College : ");
        String college = in.nextLine();
        System.out.print("Marks: ");
        float marks = in.nextFloat();
        System.out.println("------Student Card -------");
        System.out.println("Name: "+name);
        System.out.println("Age: "+age);
        System.out.println("College: "+college);
        System.out.println("Marks: "+marks);
        in.close();


    }
    
}
