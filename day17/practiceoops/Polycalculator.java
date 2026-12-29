package day17.practiceoops;

public class Polycalculator {
    public static void main(String[] args) {
        Calculator obj = new Calculator();
        System.out.println(obj.add(10,20));
        System.out.println(obj.add(10,20,30));
        System.out.println(obj.add(10.0,20.0));
    }
    
}
//Create a calculator with add methods accepting 2 integers, 3 integers and 2 doubles.
class Calculator{
    int add(int a,int b){
        return a+b;
    }
    int add(int a,int b,int c){
        return a+b+c;
    }
    double add(double a,double b){
         return a+b;
    }
}
