package day17.practiceoops;

public class Vehicle1 {
    public static void main(String[] args) {
        Car c = new Car();
        c.start();
        Bike b = new Bike();
        b.start();
        Bus bu = new Bus();
        bu.start();
    }
    
}
//Create a Vehicle class with a start method. Override it in Car, Bike and Bus.
class vehicle{
    void start(){
        System.out.println("Thi is run method inside vehicle class");
    }
}
class Car extends vehicle{
    @Override
    void start(){
        System.out.println("This is run method inside car class");
    }
}
class Bike extends vehicle{
    @Override
    void start(){
        System.out.println("Thi is run method inside Bike class");
    }
}
class Bus extends vehicle{
    @Override
    void start(){
        System.out.println("This is run method inside bus class");
    }
}
