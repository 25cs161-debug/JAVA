package day05;

public class Arrayinsertion {
    public static void main(String[] args) {
        
          int[] a = {10,20,30,40,50};
          int n = 5;
          int newValue = 5;
          int[] b = new int[n+1];
          b[0]=newValue;
          for(int i=1;i<n;i++){
            b[i]=a[i];
          }
          System.out.print("Original array: ");
          for(int num : a){
            System.out.print(num+" ");
          }
          System.out.println();
          System.out.print("New array: ");
          for(int nums: b){
            System.out.print(nums+" ");
       
           } }
}
    