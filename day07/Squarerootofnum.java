package day07;

public class Squarerootofnum {
    public static void main(Stringtopic[] args) {
        long num = 900;
        long start = 1;
        long end = num;
        while(start<=end){
            long mid = start+(end-start)/2;
            if(mid*mid==num){
                System.out.print("The square root of "+ num+" is " +mid);
                break;
            }
            else if(mid*mid>num){
                end = mid-1;
            }
            else{
                start = mid+1;
            }
        }

    }
    
}
