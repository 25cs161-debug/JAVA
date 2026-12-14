package day05;

import java.util.Scanner;
public class Arraycopyintoanotherarray {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int[] a = {1,2,3,4,5};
        int[] b = new int[a.length];
        for(int i=0;i<a.length;i++){
            b[i]=a[i];
        }
        b[0]=99;
        System.out.println("a[0] = "+a[0]);
        System.out.print("b[0] = "+b[0]);
        in.close();


    }
    
}
