package day11;

public class Somemorefunctionpractice {
    static void sum(int a,int b){
       System.out.print(a+b);
    }
    static void largestofthree(int a, int b, int c){
        if(a>b && a>c){
            System.out.print("The largest number is "+a);
        }
        else if(b>a && b>c){
            System.out.print("Thelargest number is "+b);
        }
        else{
            System.out.print("The largest number is "+c);
        }

    }
    static void totalmark(int a,int b,int c){
        System.out.print("Total of three subjects is "+(a+b+c));
    }
    static void leapyear(int a){
        if(a%4==0 && a%100!=0 || a%400==0){
            System.out.print("It is leap year");
        }
        else{
            System.out.print("Not a leap year");
        }
    }
    static void armstrong(int a){
        int temp = a;
        int second = a;
        int count=0;
        int sum=0;
        while(a>0){
              a/=10;
              count++;
        }
        while(second>0){
            int last = second%10;
            int power=1;
             for(int i=1;i<=count;i++){
                power*=last;
             }
             sum+=power;
             second/=10;
        }
        if(sum==temp){
            System.out.print("Armstrong");
        }
        else{
            System.out.print("Not Armstrong");
        }
    }
    static void palindrome(int a){
        int temp = a;
        int rev=0;
        while(a>0){
            int last = a%10;
            rev=(rev*10)+last;
            a/=10;
        }
        if(rev==temp){
            System.out.print("Palindrome");
        }
        else{
            System.out.print("Not Palindrome");
        }
    }
    public static void main(String[] args) {
        sum(10,20);
        System.out.println();
        largestofthree(10,20 , 30);
        System.out.println();
        totalmark(90, 80, 70);
        System.out.println();
        leapyear(2026);
        System.out.println();
        armstrong(153);
        System.out.println();
        palindrome(111);
    }

    
}
