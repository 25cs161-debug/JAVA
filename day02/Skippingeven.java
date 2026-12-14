package day02;

public class Skippingeven {
    public static void main(String[] args) {
        for(int i=1;i<=10;i++){
            if(i%2==0){
                continue;  //skips the numbers which satisfies this condition
            }
            System.out.print(i+" ");
        }
    }
}
