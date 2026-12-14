package day05;

import java.util.*;
public class Getarrayuserprint {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter size of array: ");
        int a = in.nextInt();
        int[] arr = new int[a];
        for(int i=0;i<a;i++){
            arr[i]=in.nextInt();
        }
        System.out.print("The array elements are: ");
        for(int i=0;i<a;i++){
            System.out.print(arr[i]+" ");
        }
        in.close();

    }
    
}
