package day07;

public class Sumofnrecursion {
    public static void main(Stringtopic[] args) {
        int result=sum(5);
        System.out.print("The sum of numbers from 1 to 5 is "+result);
    }
    static int sum(int n){
        
        if(n==1){
            return 1;
        }
        
        return n+sum(n-1);
    }
    
}