package day16.Inheritancepractice;

public class Multilevel3 {
    public static void main(String[] args) {
        Laptop l = new Laptop("Dell", "vostro365", 30000);
        l.display();
    }
    
}
//Create Device → Computer → Laptop. Add different specifications at each level.
class Device{
    String name;
    Device(String name){
        this.name = name;
    }
}
class Computer extends Device{
    String model;
    Computer(String name,String model){
        super(name);
        this.model = model;
    }
}
class Laptop extends Computer{
    int price;
    Laptop(String name, String model,int price){
        super(name, model);
        this.price=price;
    }
    void display(){
        System.out.println("Name of device: "+name);
        System.out.println("The model of computer: "+model);
        System.out.println("The price of laptop: "+price);
    }
}
