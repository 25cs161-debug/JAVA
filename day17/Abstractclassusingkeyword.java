package day17;

public class Abstractclassusingkeyword {
    public static void main(String[] args) {
        dog d = new dog(); //we cant create an object for abstract class animal
        d.sound();
    }
    
}
/*Abstract class means hiding the implementation details
   An abstract class is a class declared using the abstract keyword and implemented using abstract class and interfaces
   * we cannot create an object of an abstract class
   * It can contain abstarct methods(must one abstract method)
   * It can contain normal methods
   * It can contain constructors
   * It can contain instance variables and static methods
   * A child class must implement inherited abstract methods unless it is also abstract*/

abstract class animal{
    animal(){
        System.out.println("This is abstract constructor");
    }
    abstract void sound(); //abstract method its implementations are given in the inherited child class
    void eat(){
        System.out.println("This is abstract class normal method");
    }
}
class dog extends animal{
    dog(){
        System.out.println("dog class constructor");
    }
    @Override
    void sound(){
        super.eat();
        System.out.println("This is abstract class sound method overriden");
    }
}