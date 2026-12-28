package day15;

public class Multilevelinheritance {
    public static void main(String[] args) {
        C obj = new C();
        obj.display();
    }
    
}
class A{
    void display(){
        System.out.println("This is a class");
    }
}
class B extends A{
    void display(){
        super.display();
        System.out.println("This is b class");
    }
}
class C extends B{
    void display(){
        super.display();
        System.out.println("This is c class");
    }
}
