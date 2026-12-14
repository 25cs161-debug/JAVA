package day05;
import java.util.Scanner;
public class Arraydeclaration {
    public static void main(String[] args) {
        
    Scanner in = new Scanner(System.in);
         int[] a;  //declaration of array
         a= new int[5];  //memory allocation of array
         for(int i=0;i<a.length;i++){
            a[i]=in.nextInt();     //Assigning values using index using for loop
         }
         System.out.println("First element: "+a[0]);
         System.out.println("Last  element: "+a[4]);
         System.out.print("Size of array: "+a.length);
         in.close();


    }
}
