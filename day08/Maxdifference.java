package day08;

public class Maxdifference {
    public static void main(String[] args) {
        int[] b = {2,3,10,6,4,8};
        int max=b[0];
        int min=b[0];
        for(int i=0;i<b.length;i++){
             if(b[i]>max){
                max=b[i];
             }
        }
        for(int i=0;i<b.length;i++){
            if(b[i]<min){
                min=b[i];
            }
        }
        System.out.print(max-min);
    }
    
}
