package day09;

public class Maxsumconsecutive {
    public static void main(String[] args) {
        int[] b = {-2,1,-3,4,-1,2,1,-5,4};
        int max=0;
        for(int i=0;i<b.length;i++){
            int sum=0;
            for(int j=i;j<b.length;j++){
            sum+=b[j];
            if(sum>max){
                max=sum;
               }
            }
        }
        System.out.print(max);
    }
    
}
