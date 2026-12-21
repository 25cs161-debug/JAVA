package day12;

public class Methodoverloadingdiffparaorder {
    static void display(int a, String b){
        System.out.println(a+" "+b);
    }
    static void display(String a, int b){
        System.out.println(a+" "+b);
    }
    public static void main(String[] args) {
        display(10,"siddharth");
        display("Siddharth",10);
    }
    
}
