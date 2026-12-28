package day15;

public class Singleinheritance {
  public static void main(String[] args) {
    Child c = new Child();
    c.display();
  }
    
}
class Parent{
    void display(){
        System.out.println("This is parent class");
    }
}
class Child extends  Parent{
    void display(){
        super.display(); //super keyword is used to access the methods in parent class
        System.out.println("This is child class");
    }
}
