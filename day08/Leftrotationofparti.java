package day08;

public class Leftrotationofparti {
    public static void main(String[] args) {
        int[] a = {1,0,2,0,3,4};
        int j = 0;
        for(int i=0;i<a.length;i++){
            if(a[i]!=0){
                int temp = a[i];
                a[i]=a[j];
                a[j]=temp;
                j++;
            }
        }
        for(int nums: a){
            System.out.print(nums+" ");
        }
    }
}
