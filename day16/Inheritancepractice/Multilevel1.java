package day16.Inheritancepractice;

public class Multilevel1 {
    public static void main(String[] args) {
        Dog d = new Dog();
        d.dog();
    }
    
}
//Create three classes: Animal, Mammal, and Dog. Each class should have one unique method.
class Animal{
    void animal(){
        System.out.println("This is animal class");
    }
}
class Mammal extends Animal{
    void mammal(){
        super.animal();
        System.out.println("This is mammal class");
    }
}
class Dog extends Mammal{
    void dog(){
        super.mammal();
        System.out.println("This is dog class");
    }
}
