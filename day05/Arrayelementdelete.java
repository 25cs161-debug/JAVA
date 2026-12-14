package day05;

public class Arrayelementdelete {
    public static void main(String[] args) {
        int[] a = {10,20,30,40,50};
        int size = 5;
        for(int i=0;i<size-1;i++){
            a[i]=a[i+1];
        }
        for(int i=0;i<size-1;i++){
            System.out.print(a[i]+" "); 
        }
    }
    
}
