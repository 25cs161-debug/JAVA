package day17.practiceoops;

public class Shape1 {
    public static void main(String[] args) {
        circle c  = new circle();
        c.area();
        Rectangle r = new Rectangle();
        r.area();
    }
    
}
//Create a Shape class with an area method. Override it in Circle and Rectangle.
class shape{
    void area(){
        System.out.print("This is area method inside shape class");
    }
}
class circle extends shape{
    @Override
    void area(){
        System.out.println("This is area method inside circle class");
    }
}
class Rectangle extends shape{
    @Override
    void area(){
        System.out.println("Thi is area method inside rectangle class");
    }
}
