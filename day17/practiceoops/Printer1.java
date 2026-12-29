package day17.practiceoops;

public class Printer1 {
    public static void main(String[] args) {
        printer p = new printer();
        System.out.println(p.print(10));
        System.out.println(p.print("Siddharth"));
        System.out.println(p.print(10.0));
    }
    
}
//Create a class Printer with overloaded print methods for int, String and double.
class printer{
    int print(int a){
        return a;
    }
    String print(String a){
        return a;
    }
    double print(double a){
        return a;
    }
}
