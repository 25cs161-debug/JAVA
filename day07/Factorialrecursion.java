package day07;

public class Factorialrecursion {
    public static void main(Stringtopic[] args) {
        int result=fact(0);
        System.out.print("The factorial of 5 is "+result);
    }
    static int fact(int n){
        if(n==0||n==1){
            return 1;
        }
        return n*fact(n-1);
    }
    
}
                              