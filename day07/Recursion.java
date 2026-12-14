package day07;

public class Recursion {
    public static void main(Stringtopic[] args) {
        printnum(5);
    }
    static void printnum(int n){
        if(n==0){
            return;
        }
        printnum(n-1);
        System.out.print(n+" ");
    }
    
}
