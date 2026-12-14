package day05;

public class Countrepeatedeleinarray {
    public static void main(String[] args) {
        int[] a = {4,1,2,4,5,6,4};
        int target = 4;
        int count=0;
        System.out.printf("The element %d is found at the indices ",target);
        for(int i=0;i<a.length;i++){
            if(a[i]==target){
                System.out.print(i+" ");
                count++;
            }
        }
        System.out.println();
        System.out.printf("The element %d is repeated %d times",target,count);
    }
    
}
