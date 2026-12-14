package day05;

public class Arrayelementdeleteparti {
    public static void main(String[] args) {
        int[] a = {10,20,30,40,50};
        int size = 5;
        int index = 2;
        for(int i=index;i<a.length-1;i++){
            a[i]=a[i+1];
              
    }
    size--;
    for(int i=0;i<size;i++){
        System.out.print(a[i]+" ");
    }
}
}
