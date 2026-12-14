package day05;

public class Arrayinsertend {
    public static void main(String[] args) {
        int[] a = {10,20,30,40,50};
        int n = 5;
        int newvalue = 60;
        int[] b = new int[n+1];
        for(int i=0;i<n;i++){
            b[i]= a[i];
        }
        b[n]= newvalue;
        System.out.print("Original array: ");
        for(int num1: a){
            System.out.print(num1+" ");
        }
        System.out.println();
        System.out.print("New created array: ");
        for(int num2: b){
            System.out.print(num2+" ");
        }
    
    }
    
}
