package day12;

public class Staticvsnonstatic {
    static void display(){
        System.out.println("Java");
    }
    void fun(){
        System.out.println("Java");
    }
    public static void main(String[] args) {
        display(); // if the method is static we can just call the method (static members does not need object)
        // or Staticvsnonstatic.display();

        /* if the method is non static we need to create an object for the class where the method is present and we can 
        call the method using the object for example obj.methodname(); (instance members needs object)*/
        Staticvsnonstatic obj = new Staticvsnonstatic(); 
        obj.fun();
    }
    
} 

