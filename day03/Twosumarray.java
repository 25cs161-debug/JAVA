package day03;

import java.util.Scanner;
public class Twosumarray {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int a = in.nextInt();
        int target = in.nextInt();
        int[] arr = new int[a];
        for(int i=0;i<arr.length;i++){
            arr[i]=in.nextInt();
        }
        for(int j=0;j<arr.length;j++){
            for(int k=j+1;k<arr.length;k++){ //k starts from j+1 because same pair is not repeated 
                if(arr[j]+arr[k]==target){
                    System.out.println("["+arr[j]+" "+arr[k]+"]");
                }
            }
        }
        in.close();

        
    }
    
}
