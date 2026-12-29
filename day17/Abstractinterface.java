package day17;

public class Abstractinterface {
    public static void main(String[] args) {
        b obj = new b();
        obj.abc();
        obj.def();
        obj.ghi(); //to call default method in interface we can use child object
        a.display(); //to call static method in interface use interfacename.methodname()
    }
    
}
//abstract methods using interface
interface a{
    void abc(); //abstract method
    void def(); //abstract method
    default void ghi(){
        System.out.println("default method");
        run(); //to call the private method we need default method
    }
    static void display(){
       System.out.println("default method"); 
       run();   //we cannot call non static method inside static method
    }
    private static void run(){ //if we change the private to  private static we can call this methods inside another static method
        System.out.println("This is private method");
    }

    
}
class b implements a{
    public void abc(){
        System.out.println("abc method");
    }
    public void def(){
        System.out.println("def method");
    }
  
}
