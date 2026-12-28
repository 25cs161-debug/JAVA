package day16.Inheritancepractice;

public class Single1 {
    public static void main(String[] args) {
        Car c = new Car();
        c.drive();
    }
    
}
//Create a Vehicle class with start() and stop() methods. Create a Car class that inherits Vehicle and adds a drive() method.
class Vehicle{
    void start(){
        System.out.println("This is vehicle class start method");
    }
    void stop(){
        System.out.println("This is vehicle class stop method");
    }
}
class Car extends Vehicle{
    void drive(){
        super.start();
        super.stop();
        System.out.print("This is car class drive method");
    }
}
