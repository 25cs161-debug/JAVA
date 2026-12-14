package day06;

public class Secondlargestarrayele {
    public static void main(String[] args) {
        int[] a = {10,9,8,7,6};
        for(int i=0;i<a.length;i++){
            for(int j=0;j<a.length;j++){
                if(a[i]<a[j]){
                    int temp =a[i];
                    a[i]=a[j];
                    a[j]=temp;
                }
            }
        }
        System.out.print("The second largest element is: "+a[a.length-2]);
        

    }
    
}
