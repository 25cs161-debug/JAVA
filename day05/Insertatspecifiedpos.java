package day05;

public class Insertatspecifiedpos {
    public static void main(String[] args) {
        int[] a = {10,20,40,50};
        int add = 30;
        int n=4;
        int j = 0;
        int[] b = new int[n+1];
        for(int i=0;i<n;i++){
            if(a[i]<add){
                b[j]=a[i];
                j++;
            }
            else{
                break;
            }
        }
        b[j]=add;
        j++;
        for(int i=j-1;i<n;i++){
            b[i+1]=a[i];
        }
        for(int k=0;k<n+1;k++){
            System.out.print(b[k]+" ");       
        }
    }
}