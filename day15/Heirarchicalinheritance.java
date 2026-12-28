package day15;

public class Heirarchicalinheritance {
    public static void main(String[] args) {
        dev1 obj = new dev1();
        dev2 obj2 = new dev2();
        obj.display();
        obj2.display();
    }
    
}
class Base{
    void display(){
      System.out.println("This is parent class");
    }
}
class dev1 extends Base{
    void display(){
        System.out.println("This is child1 class");
    }
}
class dev2 extends Base{
    void display(){
        super.display();
        System.out.println("This is child2 class");
    }
}
