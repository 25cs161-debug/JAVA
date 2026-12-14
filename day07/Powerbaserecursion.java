package day07;

import java.util.Scanner;
public class Powerbaserecursion {
    public static void main(Stringtopic[] args) {
        Scanner in = new Scanner(System.in);
        int a = in.nextInt();
        int b = in.nextInt();
         power(a,b,1);
        in.close();

    }
    static void power(int a,int b,int ans){
        if(b==0){
            System.out.print(ans);
            return ;
        }
        power(a,b-1,ans*a);

        
        
       
    }
    
}
