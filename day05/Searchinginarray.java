package day05;

public class Searchinginarray {
    public static void main(String[] args) {
        int[] a = {10,20,30,40,50};
        int n = 5;
        int key = 30;
        int pos = 0;
        for(int i=0;i<n;i++){
            if(a[i]==key){
                pos=i;
                break;
            }
        }
        if(pos==-1){
            System.out.print("Value not found");
        }
        else{
            for(int i=pos;i<n-1;i++){
                a[i]=a[i+1];
            }
            n--;
            for(int i=0;i<n;i++){
                System.out.print(a[i]+" ");
            }
        }
    }
}
