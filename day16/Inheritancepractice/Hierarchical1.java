package day16.Inheritancepractice;

public class Hierarchical1 {
    public static void main(String[] args) {
        
    
    Circle c = new Circle(5);
    Rectangle r = new Rectangle(12, 15);
    Triangle t = new Triangle(10, 20);
    c.area1();
    r.area2();
    t.area3();
    }
}
//Create a Shape parent class and Circle, Rectangle, and Triangle child classes. Each child should calculate its own area.
class Shape{
   float radius;
   float length;
   float width;
   int base;
   float height;
   Shape(float radius){
    this.radius=radius;
   }
   Shape(float length,float width){
    this.length=length;
    this.width=width;
   }
   Shape(int base,float height){
    this.base=base;
    this.height=height;
   }
}
class Circle extends Shape{
    Circle(float radius){
        super(radius);
    }
    void area1(){
        double area = Math.PI*radius*radius;
        System.out.println("The area of circle is: "+area);

    }
}
class Rectangle extends Shape{
    Rectangle(float length,float width){
        super(length, width);
    }
    void area2(){
        double area = length*width;
        System.out.println("The area of rectangle is: "+area);
    }
}
class Triangle extends Shape{
    Triangle(int base,float height){
        super(base, height);
    }
    void area3(){
        double area = 0.5*base*height;
        System.out.println("The area of rectangle is: "+area);
    }
}

