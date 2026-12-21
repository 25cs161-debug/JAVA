package day12;

public class Methodoverloadingdiffdatatype {
    static int add(int a,int b){
        return a+b;
    }
    static double add(double a, double b){
        return a+b;
    }
    public static void main(String[] args) {
        System.out.print(add(10,20));
        System.out.println();
        System.out.print(add(10.00,20.00));
    }
    
}
