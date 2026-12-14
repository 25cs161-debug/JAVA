package day07;

public class Reverseofnumrecursion {
     public static void main(Stringtopic[] args) {
        printnum(5);
    }
    static void printnum(int n){
        if(n==0){
            return;
        }
        System.out.print(n+" ");
        printnum(n-1);
        
    }
}
