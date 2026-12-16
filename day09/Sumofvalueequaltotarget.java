package day09;

public class Sumofvalueequaltotarget {
    public static void main(String[] args) {
        int[] a = {2,7,11,18};
        int target = 9;
        for(int i=0;i<a.length;i++){
            for(int j=i+1;j<a.length;j++){
                if(a[i]+a[j]==target){
                    System.out.print(i+" "+j);
                }
            }
        }
    }
    
}
