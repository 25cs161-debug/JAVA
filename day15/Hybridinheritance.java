package day15;

class Animal {
    void eat() {
        System.out.println("This animal eats food.");
    }
}


interface Swimmer {
    default void swim() {
        System.out.println("Swimming in water.");
    }
}


interface Flyer {
    default void fly() {
        System.out.println("Flying in the sky.");
    }
}


class Duck extends Animal implements Swimmer, Flyer { //combination of single inheritance and multiple inheritance
    void quack() {
        System.out.println("Duck says quack!");
    }
}

public class Hybridinheritance {
    public static void main(String[] args) {
        Duck donald = new Duck();
        donald.eat();   
        donald.swim();  
        donald.fly();   
        donald.quack(); 
    }
}
