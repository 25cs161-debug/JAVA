package day17;

public class Functionalinterface {
    public static void main(String[] args) {
        Calculator c = (a,b)->a+b; //lambda expression
        System.out.println(c.add(10,20));
    }
    
}
@FunctionalInterface //functional interface contains only one abstract method and it is mainly used for the purpose of lambda 
interface Calculator{
    int add(int a,int b);
}