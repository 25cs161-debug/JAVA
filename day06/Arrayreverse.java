package day06;

public class Arrayreverse {
    public static void main(String[] args) {
        int[] a = {5,7,2,4,3};
        for(int i=0,j=a.length-1;i<=j;i++,j--){
            int temp = a[i];
            a[i]=a[j];
            a[j]=temp;
        }
        for(int nums: a){
            System.out.print(nums+" ");
        }
    }
    
}
