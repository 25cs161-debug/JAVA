package day05;

public class Insertatspcindex {
    public static void main(String[] args) {
        int[] a = {10,20,30,40,50};
        int n = 5;
        int pos = 2;
        int value = 25;
        int[] b = new int[n+1];
        for(int i=0;i<pos;i++){
             b[i]=a[i];
        }
        b[pos]=value;
        for(int i=pos;i<n;i++){
            b[i+1]=a[i];
        }
        System.out.print("Old array: ");
        for(int num1: a){
            System.out.print(num1+" ");
        }
        System.out.println();
        System.out.print("New array: ");
        for(int num2: b){
            System.out.print(num2+" ");
        }
    }
    
}
