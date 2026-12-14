package day06;

public class Rightrotation {
    public static void main(String[] args) {
        int[] a = {1,2,3,4,5,6};
        int k = 3;
        for(int i=0;i<k;i++){
            int last = a[a.length-1];
            for(int j=a.length-1;j>0;j--){
                      a[j]=a[j-1];
            }
            a[0]= last;
        }
        for(int nums: a){
            System.out.print(nums+" ");
        }
    }
    
}

