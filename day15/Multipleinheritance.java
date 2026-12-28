package day15;

public class Multipleinheritance {
    public static void main(String[] args) {
        derived d = new derived();
        d.display();
        d.display2();
        Demo d2 = new Demo();
        d2.show();
    }
    
}
interface parent{
    void display();
}
interface parent2{
    void display2();
}
class derived implements parent,parent2{

    @Override
    public void display() {
        System.out.println("This is method of parent");
    }
    @Override
    public void display2(){
        System.out.println("This is method of parent2");
    }
    
}
interface Aa {
    default void show() {  //when default is used we can able to implement definitions in the method
        System.out.println("Default A"); 
    }
}

interface Bb {
    default void show() {
        System.out.println("Default B");
    }
}

class Demo implements Aa ,Bb {
    @Override
    public void show() {
        Aa.super.show(); // Explicitly calls A's default method(when both methods have a same name)
        Bb.super.show(); // Explicitly calls B's default method(when both methods have a same name)
    }
}
 
