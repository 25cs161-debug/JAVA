package day06;

public class Maxandminarray {
    public static void main(String[] args) {
        int[] a = {1,2,3,4,5};
        int max = a[0];
        int min = a[0];
        int maxindex = 0;
        int minindex = 0;
        for(int i=0;i<a.length;i++){
            if(a[i]>max){
                max=a[i];
                maxindex = i;
            }
        }
        for(int i=0;i<a.length;i++){
            if(a[i]<min){
                min = a[i];
                minindex = i;
            }
        }
        System.out.printf("Max element %d and index %d",max,maxindex);
        System.out.println();
        System.out.printf("Min element %d and index %d",min,minindex);
        System.out.println();
        System.out.print("Difference is "+(max-min));
    }
    
}
