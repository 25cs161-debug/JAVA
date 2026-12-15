package day08;

public class Leftandrightsumequal {
    public static void main(String[] args) {
        int[] a = {1,2,1,5,6,5,2,2};
        for(int i=0;i<a.length;i++){
            int leftsum = 0;
            int rightsum=0;
            for(int j=i-1;j>=0;j--){
                  leftsum+=a[j];
            }
            for(int k=i+1;k<a.length;k++){
                rightsum+=a[k];
            }
            if(leftsum==rightsum){
                System.out.print(a[i]);
                
            }
            
        }
    }
    
}
